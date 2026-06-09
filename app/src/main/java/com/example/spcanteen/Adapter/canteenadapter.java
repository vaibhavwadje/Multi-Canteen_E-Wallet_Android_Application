package com.example.spcanteen.Adapter;

import android.content.Context;
import android.util.Log;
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
import com.example.spcanteen.Fragment.Constants;
import com.example.spcanteen.Fragment.SessionManager;
import com.example.spcanteen.Model.WalletItem;
import com.example.spcanteen.Model.WalletResponse;
import com.example.spcanteen.Model.sellerResponse;
import com.example.spcanteen.R;

import java.io.IOException;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class canteenadapter extends RecyclerView.Adapter<canteenadapter.ViewHolder> {

    private Context mContext;
    private SessionManager sessionManager;
    private List<sellerResponse> categoryModels;

    public canteenadapter(Context mContext, List<sellerResponse> categoryModels) {
        this.mContext = mContext;
        this.categoryModels = categoryModels;
        this.sessionManager = new SessionManager(mContext);  // Initialize sessionManager in the constructor
    }

    @NonNull
    @Override
    public canteenadapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.row_grid_item, viewGroup, false);
        return new canteenadapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(canteenadapter.ViewHolder holder, int i) {
        final sellerResponse categoryModel = categoryModels.get(i);

        holder.text.setText(categoryModel.getStore_name());

        String path = "https://canteen.mycloudspace.in/upload/seller/";
        Glide.with(mContext)
                .load(path + categoryModel.getLogo())
                .into(holder.image);

        holder.itemView.setOnClickListener(v -> {
            sessionManager.putStringData(Constants.KEY_ID, categoryModel.getId());
            String sid = categoryModel.getId();
            walletFunction(sid);  // Pass holder to walletFunction for UI updates
        });
    }

    private void walletFunction(String sid) {
        String userid = sessionManager.getStringData(Constants.USER_ID);
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(RetrofitClient.BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        ApiService api = retrofit.create(ApiService.class);
        Call<WalletResponse> call = api.getWalletData(userid, sid);

        call.enqueue(new Callback<WalletResponse>() {
            @Override
            public void onResponse(Call<WalletResponse> call, Response<WalletResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    WalletResponse walletResponse = response.body();

                    if (walletResponse.getAmount() != null && !walletResponse.getAmount().isEmpty()) {
                        WalletItem item = walletResponse.getAmount().get(0); // First item assumed relevant
                        String walletAmount = "Wallet Amount for " + item.getName() + " is " + item.getAmount() + " ₹";
                        showWalletDialog(walletAmount);  // Call function to show the dialog
                    } else {
                        showWalletDialog("Wallet Amount is 0 ₹");
                    }
                } else {
                    showWalletDialog("Wallet Amount is 0 ₹");
                }
            }

            @Override
            public void onFailure(Call<WalletResponse> call, Throwable t) {
                Toast.makeText(mContext, "Failed to fetch data: " + t.getMessage(), Toast.LENGTH_SHORT).show();
                showWalletDialog("Wallet Amount is 0 ₹");
            }
        });
    }

    private void showWalletDialog(String message) {
        new android.app.AlertDialog.Builder(mContext)
                .setTitle("Wallet Balance")
                .setMessage(message)
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .show();
    }

    @Override
    public int getItemCount() {
        return categoryModels.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView text, idwallet;
        ImageView image;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            text = itemView.findViewById(R.id.text);
            image = itemView.findViewById(R.id.image);
            idwallet = itemView.findViewById(R.id.idwallet); // Ensure this exists in row_grid_item.xml
        }
    }
}
