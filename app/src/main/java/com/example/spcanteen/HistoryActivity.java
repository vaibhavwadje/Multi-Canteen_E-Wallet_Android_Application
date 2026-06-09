package com.example.spcanteen;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;


import com.example.spcanteen.Adapter.Historyadapter;
import com.example.spcanteen.Api.ApiService;
import com.example.spcanteen.Api.RetrofitClient;
import com.example.spcanteen.Fragment.Constants;
import com.example.spcanteen.Fragment.SessionManager;

import com.example.spcanteen.Model.historyResponse;
import com.example.spcanteen.Model.historylist;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class HistoryActivity extends AppCompatActivity {
    FloatingActionButton fabaddgatepass;
    ProgressDialog progressDialog;
    RecyclerView employee_list;
    LinearLayout linearnoitem;
    //  SwipeRefreshLayout mSwipeRefreshLayout;
    Historyadapter categoryAdapter;
    //SessionManager sessionManager;
    BottomNavigationView bottomNavigationView;
    SessionManager sessionManager;
    List<historyResponse> categorylist = new ArrayList<>();

    @SuppressLint("MissingInflatedId")
    @android.support.RequiresApi(api = Build.VERSION_CODES.HONEYCOMB)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        BottomNavigationView bottomNavigationView = findViewById(R.id.bottom_navigation);

        // Set Home selected
        bottomNavigationView.setSelectedItemId(R.id.navigation_home);
        bottomNavigationView.setSelectedItemId(R.id.navigation_order);
        bottomNavigationView.setSelectedItemId(R.id.navigation_cart);
        bottomNavigationView.setSelectedItemId(R.id.navigation_profile);


        bottomNavigationView.setSelectedItemId(R.id.navigation_order);
        // Perform item selected listener
        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {

                switch (item.getItemId()) {
                    case R.id.navigation_home:
                        startActivity(new Intent(HistoryActivity.this, sellerlistActivity.class));

                        return true;
                    case R.id.navigation_order:
                        Intent history = new Intent(HistoryActivity.this, HistoryActivity.class);

                        return true;
                    case R.id.navigation_cart:
                        startActivity(new Intent(HistoryActivity.this, CartActivity.class));

                        return true;
                    case R.id.navigation_profile:
                        Intent Profileintent = new Intent(HistoryActivity.this, ProfileActivity.class);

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


    private void loadJSONCategory() {
        String user_id = sessionManager.getStringData(Constants.USER_ID);
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(RetrofitClient.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService api = retrofit.create(ApiService.class);
        Call<historylist> call = api.historylist(user_id);

        call.enqueue(new Callback<historylist>() {
            @Override
            public void onResponse(Call<historylist> call, Response<historylist> response) {
                if (response.isSuccessful()) {
                    List<historyResponse> categoryItems = response.body().getCategorylist();
                    employee_list.removeAllViews();
                    categorylist.clear();

                    if (categoryItems != null && !categoryItems.isEmpty()) {
                        // Reverse the list to show the latest entry first
                        Collections.reverse(categoryItems);
                        categorylist.addAll(categoryItems);

                        linearnoitem.setVisibility(View.GONE);
                        employee_list.setVisibility(View.VISIBLE);

                        categoryAdapter = new Historyadapter(HistoryActivity.this, categorylist);
                        RecyclerView.LayoutManager mLayoutManager = new LinearLayoutManager(HistoryActivity.this);
                        employee_list.setLayoutManager(mLayoutManager);
                        employee_list.setAdapter(categoryAdapter);
                    }
                } else {
                    showNoDataMessage();
                    handleResponseError(response);
                }
            }


            @Override
            public void onFailure(Call<historylist> call, Throwable t) {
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

    private void handleResponseError(Response<historylist> response) {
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