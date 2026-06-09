package com.example.spcanteen;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.spcanteen.Api.ApiService;
import com.example.spcanteen.Api.RetrofitClient;
import com.example.spcanteen.Fragment.Constants;
import com.example.spcanteen.Fragment.SessionManager;
import com.example.spcanteen.Model.Deleteres;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class orderplaced extends AppCompatActivity {

    TextView txtbal;
    Button idshop;
    SessionManager sessionManager;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_orderplaced);

        sessionManager = new SessionManager(this);
        txtbal = findViewById(R.id.txtbal);
        idshop = findViewById(R.id.idshop);
        clearCartAndProceed();
        String balence = getIntent().getStringExtra("wallet");



        txtbal.setText("Your Wallet Balence is "+balence);
        idshop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(orderplaced.this,sellerlistActivity.class);
                startActivity(i);
                finish();
            }
        });



    }
    @Override
    public void onBackPressed() {
        // Navigate to sellerlistActivity on back press
        super.onBackPressed();
        Intent intent = new Intent(orderplaced.this, sellerlistActivity.class);
        startActivity(intent);
        finish();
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
                        Toast.makeText(orderplaced.this, "Cart cleared successfully", Toast.LENGTH_SHORT).show();


                    }
                    else {
                        Toast.makeText(orderplaced.this, result.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(orderplaced.this, "Failed to clear cart. Try again.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<Deleteres> call, Throwable t) {
                Toast.makeText(orderplaced.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

    }
}