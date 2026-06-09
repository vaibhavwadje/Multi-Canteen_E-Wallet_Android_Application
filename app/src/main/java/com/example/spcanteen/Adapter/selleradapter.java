package com.example.spcanteen.Adapter;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.spcanteen.Api.ApiService;
import com.example.spcanteen.Api.RetrofitClient;
import com.example.spcanteen.CanteenproductActivity;
import com.example.spcanteen.Fragment.Constants;
import com.example.spcanteen.Fragment.SessionManager;
import com.example.spcanteen.Model.Deleteres;
import com.example.spcanteen.Model.cartListResponse;
import com.example.spcanteen.Model.cartlist;
import com.example.spcanteen.Model.sellerResponse;
import com.example.spcanteen.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class selleradapter extends RecyclerView.Adapter<selleradapter.ViewHolder>{

    private Context mContext;
    SessionManager sessionManager;
    List<sellerResponse> categoryModels = new ArrayList<sellerResponse>();

    public selleradapter(Context mContext, List<sellerResponse> categoryModels) {
        this.mContext = mContext;
        this.categoryModels = categoryModels;
    }


    @NonNull
    @Override
    public selleradapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.row_grid_item, viewGroup, false);
        return new selleradapter.ViewHolder(view);
    }



    @Override
    public void onBindViewHolder(selleradapter.ViewHolder holder, final int i) {
        final sellerResponse categoryModel=categoryModels.get(i);


        holder.text.setText(categoryModel.getStore_name());

        String path = "https://canteen.mycloudspace.in/upload/seller/";
        Glide.with(mContext)
                .load(path+categoryModel.getLogo())
                .into(holder.image);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
        sessionManager = new SessionManager(mContext);
        sessionManager.putStringData(Constants.KEY_ID,categoryModel.getId());

        String sid = categoryModel.getId();
        check(sid);

//                Intent intent =new Intent(mContext, CanteenproductActivity.class);
//                intent.putExtra("sellerid",categoryModel.getId());
//                intent.putExtra("name",categoryModel.getName());
//                intent.putExtra("Image",categoryModel.getLogo());
//                intent.putExtra("storename",categoryModel.getStore_name());
//
//
//                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//                mContext.startActivity(intent);

        }
        });

        }

private void showConfirmDialog() {
        if (mContext instanceof Activity) {
        Activity activity = (Activity) mContext;
        if (activity.isFinishing() || activity.isDestroyed()) {
        Toast.makeText(mContext, "Activity is not in a valid state to show dialog", Toast.LENGTH_SHORT).show();
        return;
        }

        activity.runOnUiThread(() -> {
        AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
        builder.setTitle("Cart Conflict");
        builder.setMessage("You already have items in your cart from a different seller. Would you like to clear the cart and add items from this seller instead?");
        builder.setPositiveButton("Yes", (dialog, which) -> {
        clearCartAndProceed();
        dialog.dismiss();
        });
        builder.setNegativeButton("No", (dialog, which) -> dialog.dismiss());
        AlertDialog alertDialog = builder.create();
        alertDialog.show();
        });
        } else {
        Toast.makeText(mContext, "Cannot show dialog, invalid context", Toast.LENGTH_SHORT).show();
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
        Toast.makeText(mContext, "Cart cleared successfully", Toast.LENGTH_SHORT).show();

        }
        else {
        Toast.makeText(mContext, result.getMessage(), Toast.LENGTH_SHORT).show();
        }
        } else {
        Toast.makeText(mContext, "Failed to clear cart. Try again.", Toast.LENGTH_SHORT).show();
        }
        }

@Override
public void onFailure(Call<Deleteres> call, Throwable t) {
        Toast.makeText(mContext, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
        }
        });

        }



private void check(String sid) {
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

       // Toast.makeText(mContext, "item" + totalItems, Toast.LENGTH_SHORT).show();

        // Show the dialog if there are items in the cart
        if (totalItems > 0) {
       // Toast.makeText(mContext, "is greater than 0 and sid is not the same", Toast.LENGTH_SHORT).show();
        showConfirmDialog(); // Trigger dialog
        } else {
        // Cart is empty; go back
        //Toast.makeText(mContext, "Cart is empty", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(mContext, CanteenproductActivity.class);
        intent.putExtra("sellerid", sid);


        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        mContext.startActivity(intent);
        }
        } else {
        // No items in the cart
      //  Toast.makeText(mContext, "Cart is empty", Toast.LENGTH_SHORT).show();

        Intent intent = new Intent(mContext, CanteenproductActivity.class);
        intent.putExtra("sellerid", sid);


        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        mContext.startActivity(intent);
        }
        } else {
        // Handle API response failure
        Toast.makeText(mContext, "Failed to fetch data", Toast.LENGTH_SHORT).show();
        }
        }

@Override
public void onFailure(Call<cartlist> call, Throwable t) {
        // Handle failure scenario
        Toast.makeText(mContext, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
        }
        });

        }


//    private void check(String action, String userid,String sid) {
//        Retrofit retrofit = new Retrofit.Builder()
//                .baseUrl(RetrofitClient.BASE_URL)
//                .addConverterFactory(GsonConverterFactory.create())
//                .build();
//
//        ApiService api = retrofit.create(ApiService.class);
//        Call<cartlist> call = api.viewcart(action, userid);
//
//        call.enqueue(new Callback<cartlist>() {
//            @Override
//            public void onResponse(Call<cartlist> call, Response<cartlist> response) {
//                if (response.isSuccessful() && response.body() != null) {
//                    List<cartListResponse> categoryItems = response.body().getCategorylist();
//
//                    if (categoryItems != null && !categoryItems.isEmpty()) {
//
//
//                        // Calculate total price and total items
//
//                        int totalItems = 0;
//
//                        for (cartListResponse item : categoryItems) {
//                            String priceString = item.getDiscounted_price();
//                            String quantityString = item.getQty();
//                            if (priceString != null && !priceString.isEmpty() &&
//                                    quantityString != null && !quantityString.isEmpty()) {
//                                double price = Double.parseDouble(priceString);
//                                int quantity = Integer.parseInt(quantityString);
//
//                            }
//                            tototalItems++;
//                        }
//
//
//
//
//
//                    } else {
//                        showNoDataMessage();
//                    }
//                } else {
//                    showNoDataMessage();
//                    Toast.makeText(CartActivity.this, "Failed to fetch data", Toast.LENGTH_SHORT).show();
//                }
//            }
//
//            @Override
//            public void onFailure(Call<cartlist> call, Throwable t) {
//                showNoDataMessage();
//                Toast.makeText(CartActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
//            }
//        });
//    }

    @Override
    public int getItemCount() {
        return categoryModels.size();
    }
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView text;

        ImageView image;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            text=itemView.findViewById(R.id.text);
            image=itemView.findViewById(R.id.image);


        }
    }
}