package com.example.spcanteen;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.spcanteen.Adapter.ProductAdapter;

import com.example.spcanteen.Api.ApiService;
import com.example.spcanteen.Api.RetrofitClient;
import com.example.spcanteen.Fragment.Constants;
import com.example.spcanteen.Fragment.SessionManager;
import com.example.spcanteen.Model.ProductResponse;
import com.example.spcanteen.Model.productlist;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class Productactivity extends AppCompatActivity {
    FloatingActionButton floatingActionButton;
    ProgressDialog progressDialog;
    RecyclerView employee_list;
    LinearLayout linearnoitem;
    //  SwipeRefreshLayout mSwipeRefreshLayout;
    SessionManager sessionManager;
    ProductAdapter categoryAdapter;

    ImageView idimage;
    //SessionManager sessionManager;
    BottomNavigationView bottomNavigationView;
    List<ProductResponse> categorylist = new ArrayList<>();

    @SuppressLint("MissingInflatedId")
    @android.support.RequiresApi(api = Build.VERSION_CODES.HONEYCOMB)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_productactivity);
        floatingActionButton=findViewById(R.id.floatingActionButton);
        idimage = findViewById(R.id.idimage);
        Intent intent=getIntent();
        String c_id=intent.getStringExtra("categoryid");
       // Toast.makeText(this, "c_id"+c_id, Toast.LENGTH_SHORT).show();
        String categoryname = intent.getStringExtra("name");
        String Categoryimg = intent.getStringExtra("Image");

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
                        startActivity(new Intent(Productactivity.this, sellerlistActivity.class));
                        overridePendingTransition(0, 0);
                        return true;
                    case R.id.navigation_order:
                        startActivity(new Intent(Productactivity.this, HistoryActivity.class));
                        overridePendingTransition(0, 0);
                        return true;
                    case R.id.navigation_cart:
                        startActivity(new Intent(Productactivity.this, CartActivity.class));
                        overridePendingTransition(0, 0);
                        return true;
                    case R.id.navigation_profile:
                        Intent Profileintent = new Intent(Productactivity.this, ProfileActivity.class);
                        Profileintent.putExtra("0", " 0");
                        startActivity(Profileintent);
                        return true;


                }
                return false;
            }
        });

        floatingActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(Productactivity.this, CartActivity.class);
                startActivity(i);
            }
        });
        // Load the image into ImageView using Glide
        if (Categoryimg != null && !Categoryimg.isEmpty()) {
            Glide.with(this)
                    .load(Categoryimg)
                    .placeholder(R.drawable.placeholder)
                    .into(idimage);
        } else {
           // idimage.setImageResource(com.google.android.material.R.drawable.abc_ic_star_black_48dp); // Default image if URL is empty
        }
        sessionManager = new SessionManager(this);
        String s_id = sessionManager.getStringData(Constants.KEY_ID);
       // Toast.makeText(this, "sid"+s_id, Toast.LENGTH_SHORT).show();

        // Initialize views
        employee_list = findViewById(R.id.employee_list);
        linearnoitem = findViewById(R.id.linearnoitem);
        progressDialog = new ProgressDialog(this);

        // Initialize RecyclerView with an empty adapter
        categoryAdapter = new ProductAdapter(getApplicationContext(), categorylist);
        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(this, 1);
        employee_list.setLayoutManager(layoutManager);
        employee_list.setAdapter(categoryAdapter);

        // Load data
        loadJSONCategory(c_id,s_id);
    }

//    private void loadJSONCategory(String c_id, String s_id) {
//        Retrofit retrofit  = new Retrofit.Builder()
//                .baseUrl(RetrofitClient.BASE_URL)
//                .addConverterFactory(GsonConverterFactory.create())
//                .build();
//
//        ApiService api = retrofit.create(ApiService.class);
//        Call<productlist>call = api.product(c_id)
//    }

     private void loadJSONCategory(String c_id, String s_id) {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(RetrofitClient.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService api = retrofit.create(ApiService.class);
        Call<productlist> call = api.product(c_id,s_id);

        call.enqueue(new Callback<productlist>() {
            @Override
            public void onResponse(Call<productlist> call, Response<productlist> response) {
                if (response.isSuccessful() && response.body() != null) {
                    List<ProductResponse> categoryItems = response.body().getCategorylist();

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
            public void onFailure(Call<productlist> call, Throwable t) {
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

    private void handleResponseError(Response<productlist> response) {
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