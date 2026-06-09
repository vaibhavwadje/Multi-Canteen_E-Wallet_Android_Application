package com.example.spcanteen;

import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.spcanteen.Api.ApiService;
import com.example.spcanteen.Api.RetrofitClient;
import com.example.spcanteen.Fragment.Constants;
import com.example.spcanteen.Fragment.SessionManager;
import com.example.spcanteen.Model.UserLoginResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class LoginActivity extends AppCompatActivity {

    TextView tvSignUp;
    Button btnLogin;
    EditText edtLoginMobile ,imgLoginPassword;
    SessionManager sessionManager;
    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        sessionManager = new SessionManager(this);

        // Check if the user is already logged in, redirect to DashboardActivity
        if (sessionManager.isLoggedIn()) {
            startActivity(new Intent(LoginActivity.this, sellerlistActivity.class));
            finish();
        }
        tvSignUp = findViewById(R.id.tvSignUp);
        edtLoginMobile =findViewById(R.id.edtLoginMobile);
        imgLoginPassword=findViewById(R.id.imgLoginPassword);
        btnLogin=findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String mobile = edtLoginMobile.getText().toString();
                String pass = imgLoginPassword.getText().toString();
                login(mobile ,pass);
            }
        });
        tvSignUp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(LoginActivity.this,RegisterActivity.class);
                startActivity(i);
            }
        });


    }

    private void login(String mobile, String pass) {

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(RetrofitClient.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        ApiService api = retrofit.create(ApiService.class);
        Call<UserLoginResponse> call = api.userLogin( mobile, pass);
        call.enqueue(new Callback<UserLoginResponse>() {
            @Override
            public void onResponse(Call<UserLoginResponse> call, Response<UserLoginResponse> response) {
                DialogInterface process_dialog;
                if (response.isSuccessful()) {

                    UserLoginResponse resp = response.body();
                    if (resp != null) {
                        if (resp.getStatus().equals("success")) {
                            sessionManager.setLoggedIn(true);
                            // Store data
                            sessionManager.putStringData(Constants.USER_ID, resp.getId());
                            sessionManager.putStringData(Constants.NAME, resp.getName());
                            sessionManager.putStringData(Constants.EMAIL, resp.getEmail());
                            sessionManager.putStringData(Constants.MOBILE, resp.getMobile());
                            sessionManager.putStringData(Constants.Image, resp.getU_image());
                            sessionManager.putStringData(Constants.SID, resp.getS_id());


                            // Debugging logs
                            Log.d("SessionSave", "Saved USER_ID: " + resp.getId());
                            Log.d("SessionSave", "Saved NAME: " + resp.getName());
                            Log.d("SessionSave", "Saved EMAIL: " + resp.getEmail());
                            Log.d("SessionSave", "Saved MOBILE: " + resp.getMobile());
                            Log.d("SessionSave", "Saved MOBILE: " + resp.getU_image());

                            // Navigate to next activity
                            Intent intent = new Intent(LoginActivity.this, sellerlistActivity.class);
                            startActivity(intent);
                            finish();
                        } else {
                            Toast.makeText(LoginActivity.this, "Invalid Details", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(LoginActivity.this, "No user found", Toast.LENGTH_SHORT).show();
                    }
                } else {

                    System.out.println("Error" + response.errorBody());
                    switch (response.code()) {
                        case 404:
                            Toast.makeText(LoginActivity.this, "Server error 404", Toast.LENGTH_SHORT).show();
                            break;
                        case 500:
                            Toast.makeText(LoginActivity.this, "Server broken", Toast.LENGTH_SHORT).show();
                            break;
                        default:
                            Toast.makeText(LoginActivity.this, "unknown error", Toast.LENGTH_SHORT).show();
                            break;
                    }
                }

            }

            @Override
            public void onFailure(Call<UserLoginResponse> call, Throwable t) {

                Toast.makeText(LoginActivity.this, t.getLocalizedMessage(), Toast.LENGTH_SHORT).show();
            }
        });

    }
}