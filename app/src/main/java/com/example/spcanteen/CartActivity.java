package com.example.spcanteen;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.spcanteen.Adapter.cartadapter;
import com.example.spcanteen.Api.ApiService;
import com.example.spcanteen.Api.RetrofitClient;
import com.example.spcanteen.Fragment.Constants;
import com.example.spcanteen.Fragment.SessionManager;
import com.example.spcanteen.Model.WalletItem;
import com.example.spcanteen.Model.WalletResponse;
import com.example.spcanteen.Model.cartListResponse;
import com.example.spcanteen.Model.cartlist;
import com.example.spcanteen.Model.walletlist;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
public class CartActivity extends AppCompatActivity {

    RecyclerView employee_list;
    LinearLayout linearnoitem,wall;
    ProgressDialog progressDialog;
    SessionManager sessionManager;
    cartadapter categoryAdapter;
    List<cartListResponse> categorylist = new ArrayList<>();
    TextView totalPriceText, totalItemsText, idwallet, text;
    Button idpay,buybtn;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        sessionManager = new SessionManager(this);
        String userid = sessionManager.getStringData(Constants.USER_ID);
        String sid = sessionManager.getStringData(Constants.KEY_ID);

//        Toast.makeText(this, "userid: " + userid, Toast.LENGTH_SHORT).show();
//        Toast.makeText(this, "sellerid: " + sid, Toast.LENGTH_SHORT).show();

        // Initialize views
        employee_list = findViewById(R.id.employee_list);
        linearnoitem = findViewById(R.id.linearnoitem);
        totalPriceText = findViewById(R.id.finalprice);
        totalItemsText = findViewById(R.id.idcount);
        idwallet = findViewById(R.id.idwallet);
        idpay = findViewById(R.id.idpay);
        text = findViewById(R.id.text);
        wall=findViewById(R.id.wall);
        progressDialog = new ProgressDialog(this);
        buybtn=findViewById(R.id.buybtn);        // Initialize RecyclerView and Adapter
        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(this, 1);
        employee_list.setLayoutManager(layoutManager);
        categoryAdapter = new cartadapter(this, categorylist);
        employee_list.setAdapter(categoryAdapter);
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        // Set Home selected
        bottomNavigationView.setSelectedItemId(R.id.navigation_home);
        bottomNavigationView.setSelectedItemId(R.id.navigation_order);
        bottomNavigationView.setSelectedItemId(R.id.navigation_cart);
        bottomNavigationView.setSelectedItemId(R.id.navigation_profile);


        bottomNavigationView.setSelectedItemId(R.id.navigation_cart);
        // Perform item selected listener
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                switch (item.getItemId()) {
                    case R.id.navigation_home:
                        startActivity(new Intent(CartActivity.this, sellerlistActivity.class));
                        overridePendingTransition(0, 0);
                        return true;
                    case R.id.navigation_order:
                        startActivity(new Intent(CartActivity.this, HistoryActivity.class));
                        overridePendingTransition(0, 0);
                        return true;
                    case R.id.navigation_cart:


                        return true;
                    case R.id.navigation_profile:
                        Intent Profileintent = new Intent(CartActivity.this, ProfileActivity.class);
                        Profileintent.putExtra("0", " 0");
                        startActivity(Profileintent);
                        return true;
                }
                return false;
            }
        });


        idpay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
// Collect the required data
                String walletAmount = idwallet.getText().toString();
                String totalPrice = totalPriceText.getText().toString().replace(" ₹", "").trim();
                ArrayList<String> productDetails = new ArrayList<>();

                for (cartListResponse item : categorylist) {
                    String productInfo = String.format(Locale.getDefault(),
                            " %s x %s",
                            item.getQty(),
                            item.getName());
                            //item.getDiscounted_price());
                    productDetails.add(productInfo);
                }

                // Pass data to the PaymentActivity
                Intent intent = new Intent(CartActivity.this, billactivity.class);
                intent.putExtra("walletAmount", walletAmount);
                intent.putExtra("totalPrice", totalPrice);
                intent.putStringArrayListExtra("productDetails", productDetails);
                startActivity(intent);
            }

        });
        buybtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(CartActivity.this,sellerlistActivity.class);
                startActivity(i);
                finish();
            }
        });
        // Load data
        loadJSONCategory("view", userid,sid);
    }

    private void wallet(String userid, String sid) {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(RetrofitClient.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService api = retrofit.create(ApiService.class);
        Call<WalletResponse> call = api.getWalletData(userid, sid);

        call.enqueue(new Callback<WalletResponse>() {
            @Override
            public void onResponse(Call<WalletResponse> call, Response<WalletResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    WalletResponse walletResponse = response.body();

                    if (walletResponse.getAmount() != null) {
                        for (WalletItem item : walletResponse.getAmount()) {
                            Log.d("WalletResponse", "Name: " + item.getName());
                            Log.d("WalletResponse", "Amount: " + item.getAmount());
                            idwallet.setText(item.getAmount());

                            try {
                                // Parse wallet amount as integer
                                int walletAmount = Integer.parseInt(item.getAmount());
                                int finalPrice = (int) Double.parseDouble(totalPriceText.getText().toString().replace(" ₹", "").trim());

                                // Check if wallet balance is sufficient
                                checkWallet(walletAmount, finalPrice);

                            } catch (NumberFormatException e) {
                                Log.e("WalletResponse", "Invalid wallet amount format.", e);
                                Toast.makeText(CartActivity.this, "Invalid wallet amount format.", Toast.LENGTH_SHORT).show();
                            }
                        }
                    } else {
                        Log.e("WalletResponse", "Amount list is null.");
                        Toast.makeText(CartActivity.this, "No data available.", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Log.e("WalletResponse", "API response is not successful.");
                    if (response.errorBody() != null) {
                        try {
                            Log.e("WalletResponse", "Error body: " + response.errorBody().string());
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }

            @Override
            public void onFailure(Call<WalletResponse> call, Throwable t) {
                Log.e("WalletResponse", "API call failed: " + t.getMessage());
                Toast.makeText(CartActivity.this, "Failed to fetch data: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }


    private void checkWallet(int walletAmount, int finalPrice) {
        try {
            // Compare wallet balance with final price
            if (walletAmount >= finalPrice) {
                Log.d("CheckWallet", "Sufficient balance. Showing Pay button.");
                idpay.setVisibility(View.VISIBLE); // Show the Pay button
                text.setVisibility(View.GONE);    // Hide the message text view
            } else {
                Log.d("CheckWallet", "Insufficient balance. Showing TextView.");
                idpay.setVisibility(View.GONE);  // Hide the Pay button
                text.setVisibility(View.VISIBLE); // Show the message text view
            }
        } catch (NumberFormatException e) {
            Log.e("CheckWallet", "Invalid number format", e);
            Toast.makeText(this, "Invalid amount format. Please check your data.", Toast.LENGTH_SHORT).show();
        }
    }


    private void loadJSONCategory(String action, String userid,String sid) {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(RetrofitClient.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService api = retrofit.create(ApiService.class);
        Call<cartlist> call = api.viewcart(action, userid);

        call.enqueue(new Callback<cartlist>() {
            @Override
            public void onResponse(Call<cartlist> call, Response<cartlist> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<cartListResponse> categoryItems = response.body().getCategorylist();

                    if (categoryItems != null && !categoryItems.isEmpty()) {
                        linearnoitem.setVisibility(View.GONE);
                        employee_list.setVisibility(View.VISIBLE);
                        wall.setVisibility(View.VISIBLE);
                        categorylist.clear();
                        categorylist.addAll(categoryItems);
                        categoryAdapter.notifyDataSetChanged();

                        // Calculate total price and total items
                        double totalPrice = 0;
                        int totalItems = 0;

                        for (cartListResponse item : categoryItems) {
                            String priceString = item.getDiscounted_price();
                            String quantityString = item.getQty();
                            if (priceString != null && !priceString.isEmpty() &&
                                    quantityString != null && !quantityString.isEmpty()) {
                                double price = Double.parseDouble(priceString);
                                int quantity = Integer.parseInt(quantityString);
                                totalPrice += price * quantity;
                            }
                            totalItems++;
                        }

                        String totalPriceString = String.format(String.valueOf(totalPrice));
                        totalPriceText.setText(totalPriceString+" ₹");
                        totalItemsText.setText(String.valueOf(totalItems + " Item"));
//                        checkWallet();
                        String sid = sessionManager.getStringData(Constants.KEY_ID);
                        wallet(userid, sid); // Fetch wallet data when the activity starts

                    } else {
                        showNoDataMessage();
                    }
                } else {
                    showNoDataMessage();
                    Toast.makeText(CartActivity.this, "Failed to fetch data", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<cartlist> call, Throwable t) {
                showNoDataMessage();
                Toast.makeText(CartActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showNoDataMessage() {
        linearnoitem.setVisibility(View.VISIBLE);
        employee_list.setVisibility(View.GONE);
        wall.setVisibility(View.GONE);
    }
}