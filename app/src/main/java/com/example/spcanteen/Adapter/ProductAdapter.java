package com.example.spcanteen.Adapter;

import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.spcanteen.Api.RetrofitClient;
import com.example.spcanteen.Fragment.Constants;
import com.example.spcanteen.Fragment.SessionManager;
import com.example.spcanteen.Model.ProductResponse;
import com.example.spcanteen.Model.cartresponse;
import com.example.spcanteen.ProdutDetails;
import com.example.spcanteen.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private Context mContext;
    SessionManager sessionManager;
    List<ProductResponse> categoryModels = new ArrayList<>();

    public ProductAdapter(Context mContext, List<ProductResponse> categoryModels) {
        this.mContext = mContext;
        this.categoryModels = categoryModels;
    }

    @NonNull
    @Override
    public ProductAdapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.simmer_product_list, viewGroup, false);
        return new ProductAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ProductAdapter.ViewHolder holder, final int i) {
        final ProductResponse categoryModel = categoryModels.get(i);

        // Set original price with strikethrough
        holder.price.setText("₹ " + categoryModel.getPrice());
        holder.price.setPaintFlags(holder.price.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        String path ="https://canteen.mycloudspace.in/";
        // Set discounted price
        holder.dprice.setText("₹ " + categoryModel.getDiscounted_price());
        holder.productName.setText(categoryModel.getName());

        Glide.with(mContext)
                .load(path+categoryModel.getImage())
                .into(holder.imgThumb);

        // Initialize the quantity
        holder.tvQuantity.setText(String.valueOf(holder.quantity));

        // Add button functionality
        holder.btnAddQuantity.setOnClickListener(v -> {
            if (holder.quantity < holder.MAX_QUANTITY) {
                holder.quantity++;
                holder.tvQuantity.setText(String.valueOf(holder.quantity));
            } else {
                Toast.makeText(mContext, "Maximum quantity reached", Toast.LENGTH_SHORT).show();
            }
        });

        // Minus button functionality
        holder.btnMinusQuantity.setOnClickListener(v -> {
            if (holder.quantity > holder.MIN_QUANTITY) {
                holder.quantity--;
                holder.tvQuantity.setText(String.valueOf(holder.quantity));
            } else {
                Toast.makeText(mContext, "Minimum quantity reached", Toast.LENGTH_SHORT).show();
            }
        });
        holder.addtocart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String productid = categoryModel.getProduct_id();
                String userid = sessionManager.getStringData(Constants.USER_ID);
                String seller_id = sessionManager.getStringData(Constants.KEY_ID);
                String qty = holder.tvQuantity.getText().toString();
                String action = "add";
              //  Toast.makeText(mContext, "user id" + userid, Toast.LENGTH_SHORT).show();
              //  Toast.makeText(mContext, "productId"+productid, Toast.LENGTH_SHORT).show();
              //  Toast.makeText(mContext, "seller_id"+seller_id, Toast.LENGTH_SHORT).show();


                retrofit2.Call<cartresponse> call = RetrofitClient
                        .getInstance()
                        .getApi()
                        .addcart(action,userid, productid, qty,seller_id);

                call.enqueue(new Callback<cartresponse>() {
                    @Override
                    public void onResponse(retrofit2.Call<cartresponse> call, Response<cartresponse> response) {
                        cartresponse registerResponse = response.body();
                        System.out.println("REGISTERRESPONSE" + registerResponse.getMessage());

                        if (registerResponse != null && registerResponse.equals("Not Inserted.")) {
                            Toast.makeText(mContext, "Not Inserted", Toast.LENGTH_SHORT).show();


                        } else {
                            Toast.makeText(mContext, "Product Added ", Toast.LENGTH_SHORT).show();

                        }

                    }

                    @Override
                    public void onFailure(Call<cartresponse> call, Throwable t) {
                        Toast.makeText(mContext, t.getMessage(), Toast.LENGTH_SHORT).show();

                    }
                });
            }
        });
//        // Check if tint is initially applied
//        boolean[] isTintApplied = {true};
//
//        holder.imgFav.setOnClickListener(v -> {
//            if (isTintApplied[0]) {
//                // Remove tint
//                holder.imgFav.setColorFilter(null);
//            } else {
//                // Reapply tint
//                holder.imgFav.setColorFilter(ContextCompat.getColor(mContext, R.color.background), PorterDuff.Mode.SRC_IN);
//            }
//            isTintApplied[0] = !isTintApplied[0]; // Toggle tint state
//        });

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(mContext, ProdutDetails.class);
            intent.putExtra("productid",categoryModel.getProduct_id());
            intent.putExtra("productname", categoryModel.getName());
            intent.putExtra("oprice", categoryModel.getPrice());
            intent.putExtra("diprice", categoryModel.getDiscounted_price());
            intent.putExtra("Image", path+categoryModel.getImage());
            intent.putExtra("discription", categoryModel.getDescription());
            intent.putExtra("canteenname", categoryModel.getManufacturer());

            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            mContext.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return categoryModels.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView productName, price, tvQuantity,dprice;
        ImageView imgThumb, imgFav;
        Button btnAddQuantity, btnMinusQuantity,addtocart;

        int quantity = 1; // Initial quantity
        final int MIN_QUANTITY = 1; // Minimum quantity
        final int MAX_QUANTITY = 10; // Maximum quantity

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            sessionManager = new SessionManager(mContext);

            productName = itemView.findViewById(R.id.productName);
            //imgFav = itemView.findViewById(R.id.imgFav);
            price = itemView.findViewById(R.id.price);
            dprice = itemView.findViewById(R.id.dprice);

            imgThumb = itemView.findViewById(R.id.imgThumb);

            // Initialize quantity-related views
            tvQuantity = itemView.findViewById(R.id.tvQuantity);
            btnAddQuantity = itemView.findViewById(R.id.btnAddQuantity);
            btnMinusQuantity = itemView.findViewById(R.id.btnMinusQuantity);
            addtocart= itemView.findViewById(R.id.addtocart);


        }
    }
}
