package com.example.spcanteen;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.example.spcanteen.Adapter.Categoryslideradapter;
import com.example.spcanteen.Adapter.ImageSliderAdapter;
import com.example.spcanteen.Adapter.categoryadapter;
import com.example.spcanteen.Api.ApiService;
import com.example.spcanteen.Api.RetrofitClient;
import com.example.spcanteen.Fragment.SessionManager;
import com.example.spcanteen.Model.CategoryList;

import com.example.spcanteen.Model.CategoryResponse;
import com.example.spcanteen.Model.csliderlist;
import com.example.spcanteen.Model.mailsliderlist;
import com.example.spcanteen.Model.mailsliderlistresponse;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class CanteenproductActivity extends AppCompatActivity {
    FloatingActionButton fabaddgatepass;
    ProgressDialog progressDialog;
    RecyclerView employee_list;
    LinearLayout linearnoitem;
    SessionManager sessionManager ;
    //  SwipeRefreshLayout mSwipeRefreshLayout;
    categoryadapter categoryAdapter;
    //SessionManager sessionManager;
    BottomNavigationView bottomNavigationView;
    List<CategoryResponse> categorylist = new ArrayList<>();

    private ViewPager2 viewPager;
    private Categoryslideradapter adapter;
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
    @SuppressLint("MissingInflatedId")
    @android.support.RequiresApi(api = Build.VERSION_CODES.HONEYCOMB)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_canteens);

        viewPager = findViewById(R.id.viewPager);

        ViewPager2 viewPager = findViewById(R.id.viewPager);
        viewPager.setOrientation(ViewPager2.ORIENTATION_HORIZONTAL);
        fetchSliderImages();

        // Initialize views
        employee_list = findViewById(R.id.employee_list);
        linearnoitem = findViewById(R.id.linearnoitem);
        progressDialog = new ProgressDialog(this);
        sessionManager = new SessionManager(this);
        // Initialize RecyclerView with an empty adapter
        categoryAdapter = new categoryadapter(getApplicationContext(), categorylist);
        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(this, 2);
        employee_list.setLayoutManager(layoutManager);
        employee_list.setAdapter(categoryAdapter);


        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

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

                switch (item.getItemId()) {
                    case R.id.navigation_home:
                        startActivity(new Intent(CanteenproductActivity.this, sellerlistActivity.class));
                        overridePendingTransition(0, 0);
                        return true;
                    case R.id.navigation_order:
                        startActivity(new Intent(CanteenproductActivity.this, HistoryActivity.class));
                        overridePendingTransition(0, 0);
                        return true;
                    case R.id.navigation_cart:
                        startActivity(new Intent(CanteenproductActivity.this, CartActivity.class));
                        overridePendingTransition(0, 0);
                        return true;
                    case R.id.navigation_profile:
                        Intent Profileintent = new Intent(CanteenproductActivity.this, ProfileActivity.class);
                        Profileintent.putExtra("0", " 0");
                        startActivity(Profileintent);
                        return true;


                }
                return false;
            }
        });



        // Load data
        loadJSONCategory();

    }

    private void fetchSliderImages() {


        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(RetrofitClient.BASE_URL) // Change to your API base URL
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        ApiService apiService = retrofit.create(ApiService.class);

        Call<csliderlist> call = apiService.cslider();

        call.enqueue(new Callback<csliderlist>() {
            @Override
            public void onResponse(Call<csliderlist> call, Response<csliderlist> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<mailsliderlistresponse> images = response.body().getCategorylist();

                    if (images != null ) {
                        // Log response for debugging
                        //Log.d("API_SUCCESS", "Fetched images: " + new Gson().toJson(images));

                        // Initialize adapter and set to ViewPager
                        adapter = new Categoryslideradapter(CanteenproductActivity.this, images);
                        viewPager.setAdapter(adapter);
                    } else {
                        // Log issue and show toast
                        Log.w("API_WARNING", "No images found in API response");
                        Toast.makeText(CanteenproductActivity.this, "No images found", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    // Log API error
                    Log.e("API_ERROR", "Response unsuccessful: " + response.code());
                    Toast.makeText(CanteenproductActivity.this, "Failed to get images", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<csliderlist> call, Throwable t) {
                // Log network error
                Log.e("API_FAILURE", "Error fetching images: " + t.getMessage());
                Toast.makeText(CanteenproductActivity.this, "Network error! Please check your internet.", Toast.LENGTH_SHORT).show();
            }
        });
    }
    @Override
    protected void onResume() {
        super.onResume();

       sliderHandler.postDelayed(sliderRunnable, 3000);

    }


    @Override
    protected void onPause() {
        super.onPause();
        sliderHandler.removeCallbacks(sliderRunnable);
    }
    private void loadJSONCategory() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(RetrofitClient.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService api = retrofit.create(ApiService.class);
        Call<CategoryList> call = api.getallcategory();

        call.enqueue(new Callback<CategoryList>() {
            @Override
            public void onResponse(Call<CategoryList> call, Response<CategoryList> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<CategoryResponse> categoryItems = response.body().getCategorylist();

                    if (categoryItems != null && !categoryItems.isEmpty()) {
                        linearnoitem.setVisibility(View.GONE);
                        employee_list.setVisibility(View.VISIBLE);

                        categorylist.clear();
                        categorylist.addAll(categoryItems);
                        categoryAdapter.notifyDataSetChanged();
                    } else {
                        showNoDataMessage();
                    }
                } else {
                    showNoDataMessage();
                    handleResponseError(response);
                }
            }

            @Override
            public void onFailure(Call<CategoryList> call, Throwable t) {
                // Show no data message on failure
                showNoDataMessage();
            }
        });
    }

    private void showNoDataMessage() {
        linearnoitem.setVisibility(View.VISIBLE);
        employee_list.setVisibility(View.GONE);
        showSnack("No Data Found");
    }

    private void handleResponseError(Response<CategoryList> response) {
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


    private void showSnack(String s) {
    }

}