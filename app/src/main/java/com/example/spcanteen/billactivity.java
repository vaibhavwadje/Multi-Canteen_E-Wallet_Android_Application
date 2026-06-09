package com.example.spcanteen;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.icu.text.SimpleDateFormat;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import com.example.spcanteen.Api.ApiService;
import com.example.spcanteen.Api.RetrofitClient;
import com.example.spcanteen.Fragment.Constants;
import com.example.spcanteen.Fragment.SessionManager;
import com.example.spcanteen.Model.CheckoutResponse;
import com.example.spcanteen.Model.RegisterResponse;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class billactivity extends AppCompatActivity {

    TextView  walletAmountText,productDetailsText,totalPriceText,subbal,scheduleTimeText;
    Button paybtn ,selectTimeBtn;
    String scheduleTime = "";
    SessionManager sessionManager;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_billactivity);
        sessionManager = new SessionManager(this);
        String userid = sessionManager.getStringData(Constants.USER_ID);
        String sid = sessionManager.getStringData(Constants.KEY_ID);

        // Retrieve data from the Intent
        String walletAmount = getIntent().getStringExtra("walletAmount");
        String totalPrice = getIntent().getStringExtra("totalPrice");
        ArrayList<String> productDetails = getIntent().getStringArrayListExtra("productDetails");

        // Example: Display the data
         walletAmountText = findViewById(R.id.walletAmountText);
         totalPriceText = findViewById(R.id.totalPriceText);
         productDetailsText = findViewById(R.id.productDetailsText);
         subbal = findViewById(R.id.subbal);
        paybtn = findViewById(R.id.paybtn);
        selectTimeBtn = findViewById(R.id.selectTimeBtn);
        scheduleTimeText = findViewById(R.id.scheduleTimeText);

        selectTimeBtn.setOnClickListener(v -> selectScheduleTime());

        // Display product details
        StringBuilder detailsBuilder = new StringBuilder();
        for (String detail : productDetails) {
            detailsBuilder.append(detail).append("\n");
        }
        productDetailsText.setText(detailsBuilder.toString());

        // Display wallet and total price
        walletAmountText.setText(walletAmount);
        totalPriceText.setText("" + totalPrice);

        // Subtract total price from wallet and display remaining balance
        subwallet();
        paybtn.setOnClickListener(v -> {
            String productDetailsTextString = productDetailsText.getText().toString();

            // Call the API to send the payment details
            sendPaymentDetails(sid, userid, productDetailsTextString);
        });
    }

    private void selectScheduleTime() {
        Calendar calendar = Calendar.getInstance();
        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        TimePickerDialog timePickerDialog = new TimePickerDialog(this, (TimePicker view, int selectedHour, int selectedMinute) -> {
            scheduleTime = selectedHour + ":" + String.format("%02d", selectedMinute); // Format time properly
            scheduleTimeText.setText(scheduleTime);
        }, hour, minute, true);

        timePickerDialog.show();
    }

    private void subwallet() {
        try {
            // Retrieve wallet and total values as strings and trim spaces
            String wallet = walletAmountText.getText().toString().trim().replace("Wallet Balance: ", "");
            String total = totalPriceText.getText().toString().trim().replace("Total Price: ", "");

            // Check if the input values are empty
            if (wallet.isEmpty() || total.isEmpty()) {
                subbal.setText("Please enter valid amounts");
                Toast.makeText(this, "Wallet or Total is empty", Toast.LENGTH_SHORT).show();
                return;
            }

            // Parse wallet and total values as doubles (allowing decimal precision)
            double walletAmount = Double.parseDouble(wallet);
            double totalPrice = Double.parseDouble(total);

            // Calculate remaining balance
            double remainingBalance = walletAmount - totalPrice;

            // Set the result in the subbal TextView
            subbal.setText(""+remainingBalance);
        } catch (NumberFormatException e) {
            // Handle cases where walletAmount or totalPrice is not a valid number
            subbal.setText("Error calculating balance");
            Toast.makeText(this, "Invalid input, please check your values", Toast.LENGTH_SHORT).show();
        }
    }


    private void sendPaymentDetails(String sid, String userid, String productDetails) {

        String remainingBalance = subbal.getText().toString();
        String price = totalPriceText.getText().toString();
        // Toast.makeText(this, "sid"+sid, Toast.LENGTH_SHORT).show();
        // Toast.makeText(this, "userid"+userid, Toast.LENGTH_SHORT).show();
        // Toast.makeText(this, "Price"+price, Toast.LENGTH_SHORT).show();
        // Toast.makeText(this, "remainingBalance"+remainingBalance, Toast.LENGTH_SHORT).show();
        String schdule_time = scheduleTimeText.getText().toString();

        // Get current date and time in "yyyy-MM-dd HH:mm:ss" format
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        String currentDateTime = sdf.format(new Date());
        if (schdule_time.isEmpty()) {
            Toast.makeText(billactivity.this, "Please fill in all required fields.", Toast.LENGTH_SHORT).show();
        } else {
            // Create Retrofit instance
            retrofit2.Call<CheckoutResponse> call = RetrofitClient
                    .getInstance()
                    .getApi()
                    .checkout(userid, sid, productDetails, price, remainingBalance, schdule_time,currentDateTime);

            call.enqueue(new Callback<CheckoutResponse>() {
                @Override
                public void onResponse(retrofit2.Call<CheckoutResponse> call, Response<CheckoutResponse> response) {
                    CheckoutResponse registerResponse = response.body();
                    System.out.println("REGISTERRESPONSE" + registerResponse.getMessage());

                    if (registerResponse != null && registerResponse.equals("Not Inserted.")) {
                        Toast.makeText(billactivity.this, "Not Inserted", Toast.LENGTH_SHORT).show();


                    } else {
                        Toast.makeText(billactivity.this, "Order Successfully Placed ", Toast.LENGTH_SHORT).show();

                        Intent i = new Intent(billactivity.this, orderplaced.class);
                        i.putExtra("wallet", remainingBalance);
                        startActivity(i);
                        finish();

                    }

                }

                @Override
                public void onFailure(Call<CheckoutResponse> call, Throwable t) {
                    Toast.makeText(billactivity.this, t.getMessage(), Toast.LENGTH_SHORT).show();

                }
            });
        }

    }
}