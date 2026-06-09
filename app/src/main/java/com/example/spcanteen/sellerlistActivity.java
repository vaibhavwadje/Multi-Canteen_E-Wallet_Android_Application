package com.example.spcanteen;

import static com.example.spcanteen.R.id.weltext;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.spcanteen.Adapter.ImageSliderAdapter;
import com.example.spcanteen.Adapter.selleradapter;
import com.example.spcanteen.Api.ApiService;
import com.example.spcanteen.Api.RetrofitClient;
import com.example.spcanteen.Fragment.Constants;
import com.example.spcanteen.Fragment.SessionManager;
import com.example.spcanteen.Model.Deleteres;
import com.example.spcanteen.Model.SellerList;
import com.example.spcanteen.Model.cartListResponse;
import com.example.spcanteen.Model.cartlist;
import com.example.spcanteen.Model.mailsliderlist;
import com.example.spcanteen.Model.mailsliderlistresponse;
import com.example.spcanteen.Model.sellerResponse;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class sellerlistActivity extends AppCompatActivity {
    FloatingActionButton fabaddgatepass;
    ProgressDialog progressDialog;
    RecyclerView employee_list;
    LinearLayout linearnoitem;
    //  SwipeRefreshLayout mSwipeRefreshLayout;
    selleradapter categoryAdapter;
    //SessionManager sessionManager;
    BottomNavigationView bottomNavigationView;
    SessionManager sessionManager;
    List<sellerResponse> categorylist = new ArrayList<>();
    TextView weltext;
    private ViewPager2 viewPager;
    private ImageSliderAdapter adapter;
    private final Handler sliderHandler = new Handler();

    private final Runnable sliderRunnable = new Runnable() {
        @Override
        public void run() {
            if (viewPager.getAdapter() != null) {
                int currentItem = viewPager.getCurrentItem();
                int totalItems = viewPager.getAdapter().getItemCount();
                viewPager.setCurrentItem((currentItem + 1) % totalItems, true);
            }
            sliderHandler.postDelayed(this, 3000); // Auto-slide every 3 seconds
        }
    };

    //
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater= getMenuInflater();
        inflater.inflate(R.menu.menu_logout,menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected( MenuItem item) {

        switch (item.getItemId()){
            case R.id.action_settings:
                new AlertDialog.Builder(sellerlistActivity.this)
                        .setTitle("Confirmation !")
                        .setMessage("Are you sure you want to logout ?")
                        .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                            public void onClick(DialogInterface dialog, int which) {
                                // Continue with logout operation

                                // Assuming you have a SessionManager class
                                SessionManager sessionManager = new SessionManager(getApplicationContext());

                                // Clear the session and redirect to the login screen
                                sessionManager.logoutUser();

                                Intent intent = new Intent(getApplicationContext(), LoginActivity.class);
                                startActivity(intent);
                                Toast.makeText(sellerlistActivity.this, "Logout Successfully", Toast.LENGTH_SHORT).show();
                                finish();
                            }
                        })
                        .setNegativeButton("No", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.dismiss();
                            }
                        })
                        .setIcon(android.R.drawable.ic_dialog_alert)
                        .show();

            default:
        }

        return super.onOptionsItemSelected(item);
    }
    //
    @SuppressLint("MissingInflatedId")
    @android.support.RequiresApi(api = Build.VERSION_CODES.HONEYCOMB)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sellerlist);
        sessionManager = new SessionManager(this);

        String name = sessionManager.getStringData(Constants.NAME);
        weltext = findViewById(R.id.weltext);
        viewPager = findViewById(R.id.viewPager);
        setGreetingMessage(name);

        ViewPager2 viewPager = findViewById(R.id.viewPager);
        viewPager.setOrientation(ViewPager2.ORIENTATION_HORIZONTAL);
        fetchSliderImages();
        BottomNavigationView bottomNavigationView=findViewById(R.id.bottom_navigation);

        // Set Home selected
        bottomNavigationView.setSelectedItemId(R.id.navigation_home);
        bottomNavigationView.setSelectedItemId(R.id.navigation_order);
        bottomNavigationView.setSelectedItemId(R.id.navigation_cart);
        bottomNavigationView.setSelectedItemId(R.id.navigation_profile);


        bottomNavigationView.setSelectedItemId(R.id.navigation_home);
        // Perform item selected listener
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                switch(item.getItemId())
                {
                    case R.id.navigation_home:

                        return true;
                    case R.id.navigation_order:
                        startActivity(new Intent(sellerlistActivity.this,HistoryActivity.class));
                        return true;
                    case R.id.navigation_cart:
                        startActivity(new Intent(sellerlistActivity.this,CartActivity.class));

                        return true;
                    case R.id.navigation_profile:
                        Intent Profileintent=new Intent(sellerlistActivity.this,ProfileActivity.class);

                        startActivity(Profileintent);
                        return true;


                }
                return false;
            }
        });
        sessionManager = new SessionManager(this);

        employee_list = findViewById(R.id.employee_list);
        progressDialog = new ProgressDialog(this);
        linearnoitem = findViewById(R.id.linearnoitem);
        // mSwipeRefreshLayout = findViewById(R.id.swipetorefresh);
        FragmentManager fragmentManager = getFragmentManager();
        //sessionManager = new SessionManager(this);
        loadJSONCategory();

//        if (InternetConnection.isInternetAvailable(Suggestion.this)) {
//            mSwipeRefreshLayout.setRefreshing(true);
//            loadJSONCategory();
//        } else {
//            showSnack("Please check your Internet Connection.");
//        }

//        mSwipeRefreshLayout.setOnRefreshListener(() -> {
//            if (InternetConnection.isInternetAvailable(Suggestion.this)) {
//                mSwipeRefreshLayout.setRefreshing(true);
//                loadJSONCategory();
//            } else {
//                showSnack("Please check your Internet Connection.");
//            }
//        });
    }

    private void setGreetingMessage(String name) {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);

        String greeting;
        if (hour >= 5 && hour < 12) {
            greeting = "Good Morning, " + name;
        } else if (hour >= 12 && hour < 17) {
            greeting = "Good Afternoon, " + name;
        } else {
            greeting = "Good Evening, " + name;
        }

        weltext.setText(greeting);
    }

    private void fetchSliderImages() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(RetrofitClient.BASE_URL) // Change to your API base URL
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService apiService = retrofit.create(ApiService.class);
        Call<mailsliderlist> call = apiService.mainslider();

        call.enqueue(new Callback<mailsliderlist>() {
            @Override
            public void onResponse(Call<mailsliderlist> call, Response<mailsliderlist> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<mailsliderlistresponse> images = response.body().getCategorylist();
                    adapter = new ImageSliderAdapter(sellerlistActivity.this, images);
                    viewPager.setAdapter(adapter);
                } else {
                    Toast.makeText(sellerlistActivity.this, "Failed to get images", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<mailsliderlist> call, Throwable t) {
                Log.e("API_ERROR", "Error: " + t.getMessage());
                Toast.makeText(sellerlistActivity.this, "Error fetching images", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        check(); // Call the check() function here to refresh data when the user returns
        sliderHandler.postDelayed(sliderRunnable, 3000);

    }


    @Override
    protected void onPause() {
        super.onPause();
        sliderHandler.removeCallbacks(sliderRunnable);
    }
    private void check() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(RetrofitClient.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        String userid = sessionManager.getStringData(Constants.USER_ID);
        ApiService api = retrofit.create(ApiService.class);
        Call<cartlist> call = api.viewcart("view", userid);

        call.enqueue(new Callback<cartlist>() {
            @Override
            public void onResponse(Call<cartlist> call, Response<cartlist> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<cartListResponse> cartItems = response.body().getCategorylist();

                    if (cartItems != null && !cartItems.isEmpty()) {
                        int totalItems = cartItems.size();

                       // Toast.makeText(sellerlistActivity.this, "item" + totalItems, Toast.LENGTH_SHORT).show();

                        // Show the dialog if there are items in the cart
                        if (totalItems > 0) {
                           // Toast.makeText(sellerlistActivity.this, "is greater than 0 and sid is not the same", Toast.LENGTH_SHORT).show();
                            showConfirmDialog(); // Trigger dialog
                        } else {
                            // Cart is empty; go back
                            //Toast.makeText(sellerlistActivity.this, "Cart is empty", Toast.LENGTH_SHORT).show();

                        }
                    } else {
                        // No items in the cart
                       // Toast.makeText(sellerlistActivity.this, "Cart is empty", Toast.LENGTH_SHORT).show();


                    }
                } else {
                    // Handle API response failure
                    Toast.makeText(sellerlistActivity.this, "Failed to fetch data", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<cartlist> call, Throwable t) {
                // Handle failure scenario
                Toast.makeText(sellerlistActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

    }

    private void showConfirmDialog() {
        if (sellerlistActivity.this instanceof Activity) {
            Activity activity = (Activity) sellerlistActivity.this;
            if (activity.isFinishing() || activity.isDestroyed()) {
                Toast.makeText(sellerlistActivity.this, "Activity is not in a valid state to show dialog", Toast.LENGTH_SHORT).show();
                return;
            }

            activity.runOnUiThread(() -> {
                AlertDialog.Builder builder = new AlertDialog.Builder(sellerlistActivity.this);
                builder.setTitle("Cart Conflict");
                builder.setMessage("You already have items in your cart from a different seller. Would you like to clear the cart and add items from this seller instead?");
                builder.setPositiveButton("Yes", (dialog, which) -> {
                    clearCartAndProceed();
                    dialog.dismiss();
                });
                builder.setNegativeButton("No", (dialog, which) -> {
                    dialog.dismiss();
                    // Navigate to CartActivity
                    Intent intent = new Intent(sellerlistActivity.this, CartActivity.class);
                    startActivity(intent);
                });
                AlertDialog alertDialog = builder.create();
                alertDialog.show();
            });
        } else {
            Toast.makeText(sellerlistActivity.this, "Cannot show dialog, invalid context", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearCartAndProceed() {

        String user_id = sessionManager.getStringData(Constants.USER_ID);
        String seller_id = sessionManager.getStringData(Constants.KEY_ID);
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(RetrofitClient.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService api = retrofit.create(ApiService.class);
        Call<Deleteres> call = api.deletecart(user_id);


        call.enqueue(new Callback<Deleteres>() {
            @Override
            public void onResponse(Call<Deleteres> call, Response<Deleteres> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Deleteres result = response.body();

                    if ("success".equalsIgnoreCase(result.getMessage())) {
                        Toast.makeText(sellerlistActivity.this, "Cart cleared successfully", Toast.LENGTH_SHORT).show();


                    }
                    else {
                        Toast.makeText(sellerlistActivity.this, result.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(sellerlistActivity.this, "Failed to clear cart. Try again.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Deleteres> call, Throwable t) {
                Toast.makeText(sellerlistActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

    }


    private void loadJSONCategory() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(RetrofitClient.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService api = retrofit.create(ApiService.class);
        Call<SellerList> call = api.getallseller();

        call.enqueue(new Callback<SellerList>() {
            @Override
            public void onResponse(Call<SellerList> call, Response<SellerList> response) {
                if (response.isSuccessful()) {
                    List<sellerResponse> categoryItems = response.body().getCategorylist();
                    employee_list.removeAllViews();
                    categorylist.clear();

                    if (categoryItems != null && !categoryItems.isEmpty()) {
                        categorylist.addAll(categoryItems);
                        linearnoitem.setVisibility(View.GONE);
                        employee_list.setVisibility(View.VISIBLE);

                        // Pass the Activity context instead of application context
                        categoryAdapter = new selleradapter(sellerlistActivity.this, categorylist);
                        RecyclerView.LayoutManager mLayoutManager = new GridLayoutManager(sellerlistActivity.this, 2);
                        employee_list.setLayoutManager(mLayoutManager);
                        employee_list.setAdapter(categoryAdapter);
                    }
                } else {
                    showNoDataMessage();
                    handleResponseError(response);
                }
            }

            @Override
            public void onFailure(Call<SellerList> call, Throwable t) {
                showSnack("Failed to retrieve data");
            }
        });

}


    private void showNoDataMessage() {
        //   mSwipeRefreshLayout.setRefreshing(false);
        linearnoitem.setVisibility(View.VISIBLE);
        employee_list.setVisibility(View.GONE);
        showSnack("No Data Found");
    }

    private void handleResponseError(Response<SellerList> response) {
        showSnack("Failed to Retrieve Data");
        switch (response.code()) {
            case 404:
                showSnack("Server Error 404");
                break;
            case 500:
                showSnack("Server broken");
                break;
            default:
                showSnack("Unknown error");
                break;
        }
    }

    public void showSnack(String message) {
        Snackbar snack = Snackbar.make(findViewById(android.R.id.content), message, Snackbar.LENGTH_LONG);
        View view = snack.getView();
        FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) view.getLayoutParams();
        params.gravity = Gravity.TOP;
        view.setLayoutParams(params);
        snack.show();
    }




    public void showToast(String message) {
        Toast toast = Toast.makeText(getApplicationContext(), message, Toast.LENGTH_LONG);
        toast.setGravity(Gravity.TOP | Gravity.CENTER_VERTICAL, 0, 0);
        toast.show();
    }
}