package com.example.spcanteen.Adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.spcanteen.Api.ApiService;
import com.example.spcanteen.Api.RetrofitClient;
import com.example.spcanteen.CartActivity;
import com.example.spcanteen.Fragment.Constants;
import com.example.spcanteen.Fragment.SessionManager;

import com.example.spcanteen.Model.cartListResponse;
import com.example.spcanteen.Model.cartlist;
import com.example.spcanteen.Model.cartresponse;

import com.example.spcanteen.Model.deletresponse;
import com.example.spcanteen.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class cartadapter  extends RecyclerView.Adapter<cartadapter.ViewHolder> {

    private Context mContext;
    SessionManager sessionManager;
    List<cartListResponse> categoryModels = new ArrayList<>();

    public cartadapter(Context mContext, List<cartListResponse> categoryModels) {
        this.mContext = mContext;
        this.categoryModels = categoryModels;
    }

    @NonNull
    @Override
    public cartadapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cartlist, viewGroup, false);
        return new cartadapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(cartadapter.ViewHolder holder, final int i) {
        final cartListResponse categoryModel = categoryModels.get(i);

        // Set original price with strikethrough
        holder._tvOriginalPrice.setText("₹ " + categoryModel.getPrice());
        holder._tvOriginalPrice.setPaintFlags(holder._tvOriginalPrice.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);

        // Set discounted price
        holder._tvPrice.setText("₹ " + categoryModel.getDiscounted_price());
        holder._tvProductName.setText(" "+categoryModel.getName());

        String path = "https://canteen.mycloudspace.in/";
        Glide.with(mContext)
                .load(path+categoryModel.getImage())
                .into(holder._imgProduct);

        // Initialize the quantity
        holder.qty.setText(categoryModel.getQty());

        double discountedPrice = Double.parseDouble(categoryModel.getDiscounted_price());
        int quantity = Integer.parseInt(categoryModel.getQty());

// Calculate the total price
        double totalPrice = discountedPrice * quantity;

// Display the total price (optional, based on your requirement)
        holder._tvTotalPrice.setText("₹ " + String.format("%.2f", totalPrice));

        holder.btndelet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
               String  action = "delete";
               String p_id = categoryModel.getProduct_id();
               String user_id = sessionManager.getStringData(Constants.USER_ID);
               String  seller_id = sessionManager.getStringData(Constants.KEY_ID);
                Retrofit retrofit = new Retrofit.Builder()
                        .baseUrl(RetrofitClient.BASE_URL)
                        .addConverterFactory(GsonConverterFactory.create())
                        .build();

                ApiService api = retrofit.create(ApiService.class);
                Call<deletresponse> call = api.deletorder(action,user_id,p_id,seller_id);


                call.enqueue(new Callback<deletresponse>() {
                    @Override
                    public void onResponse(Call<deletresponse> call, Response<deletresponse> response) {
                        if (response.isSuccessful() && response.body() != null) {
                            deletresponse apiResponse = response.body();
                            // Handle the response here
                            // For example, show a success message or remove the item from the list
                            if ("success".equals(apiResponse.getStatus())) {
                                // Item deleted successfully, remove it from the list or show a success message
                                Toast.makeText(mContext, "Product deleted successfully", Toast.LENGTH_SHORT).show();
                                Intent i = new Intent(mContext, CartActivity.class);
                                mContext.startActivity(i);

                                // Finish the current activity to prevent navigating back to it
                                if (mContext instanceof Activity) {
                                    ((Activity) mContext).finish();
                                }

                            } else {
                                Toast.makeText(mContext, "Failed to delete product", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(mContext, "Error: " + response.message(), Toast.LENGTH_SHORT).show();
                        }
                    }

                    @Override
                    public void onFailure(Call<deletresponse> call, Throwable t) {
                        // Handle failure here
                        Toast.makeText(mContext, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }

    @Override
    public int getItemCount() {
        return categoryModels.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView _tvProductName, _tvPrice, _tvOriginalPrice,qty,btndelet,_tvTotalPrice;
        ImageView _imgProduct;



        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            sessionManager = new SessionManager(mContext);

            _tvProductName = itemView.findViewById(R.id._tvProductName);
            _tvPrice = itemView.findViewById(R.id._tvPrice);
            _tvOriginalPrice = itemView.findViewById(R.id._tvOriginalPrice);
            qty = itemView.findViewById(R.id.qty);
            btndelet = itemView.findViewById(R.id.btndelet);
            _tvTotalPrice = itemView.findViewById(R.id._tvTotalPrice);
            _imgProduct = itemView.findViewById(R.id._imgProduct);



        }
    }
}
