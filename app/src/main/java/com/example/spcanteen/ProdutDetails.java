package com.example.spcanteen;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.Html;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.spcanteen.Api.ApiService;
import com.example.spcanteen.Api.RetrofitClient;
import com.example.spcanteen.Fragment.Constants;
import com.example.spcanteen.Fragment.SessionManager;
import com.example.spcanteen.Model.Productdetailslist;
import com.example.spcanteen.Model.cartresponse;
import com.example.spcanteen.Model.productdetailsresponse;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.io.IOException;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProdutDetails extends AppCompatActivity {

    ImageView idimage;
    TextView name, dprice, price, tvQuantity, iddescription;
    Button addtocart, btnMinusQuantity, btnAddQuantity;
    FloatingActionButton floatingActionButton;
    SessionManager sessionManager;
    BottomNavigationView bottomNavigationView;


    int quantity = 1; // Initial quantity value
    final int MIN_QUANTITY = 1; // Minimum quantity
    final int MAX_QUANTITY = 10; // Maximum quantity

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_produt_details);

        BottomNavigationView bottomNavigationView=findViewById(R.id.bottom_navigation);
        sessionManager = new SessionManager(this);


        // Set Home selected
        bottomNavigationView.setSelectedItemId(R.id.navigation_home);
        bottomNavigationView.setSelectedItemId(R.id.navigation_order);
        bottomNavigationView.setSelectedItemId(R.id.navigation_cart);
        bottomNavigationView.setSelectedItemId(R.id.navigation_profile);


        // Perform item selected listener
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                switch(item.getItemId())
                {
                    case R.id.navigation_home:
                        startActivity(new Intent(ProdutDetails.this,sellerlistActivity.class));
                        return true;
                    case R.id.navigation_order:
                        startActivity(new Intent(ProdutDetails.this,HistoryActivity.class));
                        return true;
                    case R.id.navigation_cart:
                        startActivity(new Intent(ProdutDetails.this,CartActivity.class));

                        return true;
                    case R.id.navigation_profile:
                        Intent Profileintent=new Intent(ProdutDetails.this,ProfileActivity.class);

                        startActivity(Profileintent);
                        return true;


                }
                return false;
            }
        });


        // Get product details from Intent
        String productid = getIntent().getStringExtra("productid");
       // Toast.makeText(this, "productid is "+productid, Toast.LENGTH_SHORT).show();
        String productname = getIntent().getStringExtra("productname");
        String oprice = getIntent().getStringExtra("oprice");
        String diprice = getIntent().getStringExtra("diprice");
        String Image = getIntent().getStringExtra("Image");
        String description = getIntent().getStringExtra("discription");

        // Initialize UI Components
        //floatingActionButton = findViewById(R.id.floatingActionButton);
        idimage = findViewById(R.id.idimage);
        name = findViewById(R.id.name);
        dprice = findViewById(R.id.dprice);
        price = findViewById(R.id.price);
        tvQuantity = findViewById(R.id.tvQuantity);
        iddescription = findViewById(R.id.iddescription);
        addtocart = findViewById(R.id.addtocart);
        btnAddQuantity = findViewById(R.id.btnAddQuantity);
        btnMinusQuantity = findViewById(R.id.btnMinusQuantity);

        // Set product details in UI
        name.setText(productname);
        price.setText("₹ " + oprice);
        price.setPaintFlags(price.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        dprice.setText("₹ " + diprice);
        iddescription.setText(description);

        Glide.with(this).load(Image).into(idimage);

        // Load product description from API
        if (productid != null) {
            description(productid);
        } else {
            Toast.makeText(this, "Invalid Product ID", Toast.LENGTH_SHORT).show();
        }

        // Quantity Management
        tvQuantity.setText(String.valueOf(quantity));

        btnAddQuantity.setOnClickListener(v -> {
            if (quantity < MAX_QUANTITY) {
                quantity++;
                tvQuantity.setText(String.valueOf(quantity));
            } else {
                Toast.makeText(ProdutDetails.this, "Maximum quantity reached", Toast.LENGTH_SHORT).show();
            }
        });

        btnMinusQuantity.setOnClickListener(v -> {
            if (quantity > MIN_QUANTITY) {
                quantity--;
                tvQuantity.setText(String.valueOf(quantity));
            } else {
                Toast.makeText(ProdutDetails.this, "Minimum quantity reached", Toast.LENGTH_SHORT).show();
            }
        });

        addtocart.setOnClickListener(view -> addToCart(productid));

      //  floatingActionButton.setOnClickListener(v -> startActivity(new Intent(ProdutDetails.this, CartActivity.class)));

    }

    private void description(String productid) {
        ApiService api = RetrofitClient.getInstance().getApi();
        Call<Productdetailslist> call = api.getdetails(productid);

        call.enqueue(new Callback<Productdetailslist>() {
            @Override
            public void onResponse(Call<Productdetailslist> call, Response<Productdetailslist> response) {
                if (response.isSuccessful() && response.body() != null) {
                    Productdetailslist plist = response.body();
                    List<productdetailsresponse> detailsList = plist.getCategorylist();

                    if (detailsList != null && !detailsList.isEmpty()) {
                        productdetailsresponse item = detailsList.get(0);
                        Log.d("API Response", "Product Found: " + item.getDescription());
                        iddescription.setText(Html.fromHtml(item.getDescription()));
                    } else {
                        Log.e("API Response", "Product details list is empty.");
                        Toast.makeText(ProdutDetails.this, "No product details found", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Log.e("API Response", "API response is not successful. Response Code: " + response.code());
                    if (response.errorBody() != null) {
                        try {
                            Log.e("API Response", "Error body: " + response.errorBody().string());
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    Toast.makeText(ProdutDetails.this, "Failed to load product details", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Productdetailslist> call, Throwable t) {
                Log.e("API Response", "API call failed: " + t.getMessage());
                Toast.makeText(ProdutDetails.this, "Failed to fetch data: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void addToCart(String productid) {
        String qty = tvQuantity.getText().toString().trim();
        String user_id = sessionManager.getStringData(Constants.USER_ID);
        String seller_id = sessionManager.getStringData(Constants.KEY_ID);

        Call<cartresponse> call = RetrofitClient
                .getInstance()
                .getApi()
                .addcart("add", user_id, productid, qty, seller_id);

        call.enqueue(new Callback<cartresponse>() {
            @Override
            public void onResponse(Call<cartresponse> call, Response<cartresponse> response) {
                cartresponse registerResponse = response.body();
                if (registerResponse != null && "Not Inserted.".equals(registerResponse.getMessage())) {
                    Toast.makeText(ProdutDetails.this, "Not Inserted", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(ProdutDetails.this, "Product Added", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<cartresponse> call, Throwable t) {
                Toast.makeText(ProdutDetails.this, t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
