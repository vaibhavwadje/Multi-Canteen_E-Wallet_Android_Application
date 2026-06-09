package com.example.spcanteen;

import static android.net.Uri.parse;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.spcanteen.Adapter.canteenadapter;
import com.example.spcanteen.Api.ApiService;
import com.example.spcanteen.Api.RetrofitClient;
import com.example.spcanteen.Fragment.Constants;
import com.example.spcanteen.Fragment.SessionManager;
import com.example.spcanteen.Model.SellerList;
import com.example.spcanteen.Model.UserResponse;
import com.example.spcanteen.Model.sellerResponse;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ProfileActivity extends AppCompatActivity {
    TextView username, idcall, email, idsid;
    ImageView userimg;
    SessionManager sessionManager;
    ProgressDialog progressDialog;
    RecyclerView employee_list;
    LinearLayout linearnoitem;
    canteenadapter categoryAdapter;
    BottomNavigationView bottomNavigationView;
    List<sellerResponse> categorylist = new ArrayList<>();

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_check);

        sessionManager = new SessionManager(this);
        String uid = sessionManager.getStringData(Constants.USER_ID);
        String name = sessionManager.getStringData(Constants.NAME);
        String mail = sessionManager.getStringData(Constants.EMAIL);
        String call = sessionManager.getStringData(Constants.MOBILE);
        String uimage = sessionManager.getStringData(Constants.Image);
        String sid = sessionManager.getStringData(Constants.SID);

        //Toast.makeText(this, uimage, Toast.LENGTH_SHORT).show();

        // Initializing UI elements
        employee_list = findViewById(R.id.employee_list);
        progressDialog = new ProgressDialog(this);
        linearnoitem = findViewById(R.id.linearnoitem);
        username = findViewById(R.id.username);
        idcall = findViewById(R.id.idcall);
        email = findViewById(R.id.email);
        userimg = findViewById(R.id.userimg);
        idsid = findViewById(R.id.idsid);

        // Setting text fields
        username.setText(name);
        email.setText(mail);
        idcall.setText(call);
        idsid.setText(sid);

        // Load Image using Glide (Recommended)
        if (uimage != null && !uimage.isEmpty()) {
            Glide.with(this).load(uimage).into(userimg);
        } else {
            userimg.setImageResource(R.drawable.pro); // Set default image if URL is empty
        }

        // Load categories
        loadJSONCategory();

        bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setSelectedItemId(R.id.navigation_profile);

        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.navigation_home:
                        startActivity(new Intent(ProfileActivity.this, sellerlistActivity.class));
                        overridePendingTransition(0, 0);
                        return true;
                    case R.id.navigation_order:
                        startActivity(new Intent(ProfileActivity.this, HistoryActivity.class));
                        overridePendingTransition(0, 0);
                        return true;
                    case R.id.navigation_cart:
                        startActivity(new Intent(ProfileActivity.this, CartActivity.class));
                        overridePendingTransition(0, 0);
                        return true;
                    case R.id.navigation_profile:
                        return true;
                }
                return false;
            }
        });

       // profi(uid);
    }

//    private void profi(String uid) {
//        Retrofit retrofit = new Retrofit.Builder()
//                .baseUrl(RetrofitClient.BASE_URL)
//                .addConverterFactory(GsonConverterFactory.create())
//                .build();
//
//        ApiService apiService = retrofit.create(ApiService.class);
//        Call<UserResponse> call = apiService.profile(uid);
//
//        call.enqueue(new Callback<UserResponse>() {
//            @Override
//            public void onResponse(Call<UserResponse> call, Response<UserResponse> response) {
//                if (response.isSuccessful() && response.body() != null) {
//                    UserResponse userResponse = response.body();
//                    Log.d("ProfileResponse", "Response: " + userResponse.toString());
//
//                    String name = userResponse.getName();
//                    String mail = userResponse.getEmail();
//                    String mobile = userResponse.getMobile();
//                    //String profileImage = userResponse.getImage();
//
//                    Log.d("ProfileResponse", "Name: " + name);
//                    Log.d("ProfileResponse", "Email: " + mail);
//                    Log.d("ProfileResponse", "Mobile: " + mobile);
//                   // Log.d("ProfileResponse", "Image: " + profileImage);
//
//                    username.setText(name);
//                    email.setText(mail);
//                    idcall.setText(mobile);
//
//                    if (profileImage != null && !profileImage.isEmpty()) {
//                        Glide.with(ProfileActivity.this).load(profileImage).into(userimg);
//                    }
//                } else {
//                    Log.e("ProfileResponse", "Response unsuccessful or body is null.");
//                    if (response.errorBody() != null) {
//                        try {
//                            Log.e("ProfileResponse", "Error body: " + response.errorBody().string());
//                        } catch (IOException e) {
//                            e.printStackTrace();
//                        }
//                    }
//                    Toast.makeText(ProfileActivity.this, "Failed to load profile.", Toast.LENGTH_SHORT).show();
//                }
//            }
//
//            @Override
//            public void onFailure(Call<UserResponse> call, Throwable t) {
//                Log.e("ProfileResponse", "API call failed: " + t.getMessage());
//                Toast.makeText(ProfileActivity.this, "Failed to fetch data: " + t.getMessage(), Toast.LENGTH_SHORT).show();
//            }
//        });
 //   }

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
                    categorylist.clear();
                    if (categoryItems != null && !categoryItems.isEmpty()) {
                        categorylist.addAll(categoryItems);
                        linearnoitem.setVisibility(View.GONE);
                        employee_list.setVisibility(View.VISIBLE);
                        categoryAdapter = new canteenadapter(ProfileActivity.this, categorylist);
                        employee_list.setLayoutManager(new GridLayoutManager(ProfileActivity.this, 2));
                        employee_list.setAdapter(categoryAdapter);
                    }
                }
            }

            @Override
            public void onFailure(Call<SellerList> call, Throwable t) {
                showSnack("Failed to retrieve data");
            }
        });
    }

    public void showSnack(String message) {
        Snackbar.make(findViewById(android.R.id.content), message, Snackbar.LENGTH_LONG).show();
    }
}
