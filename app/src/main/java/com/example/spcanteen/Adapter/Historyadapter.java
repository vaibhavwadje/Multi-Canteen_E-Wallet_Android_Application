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
import com.example.spcanteen.HistoryActivity;

import com.example.spcanteen.Model.historyResponse;

import com.example.spcanteen.R;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class Historyadapter extends RecyclerView.Adapter<Historyadapter.ViewHolder>{

    private Context mContext;
    SessionManager sessionManager;
    List<historyResponse> categoryModels = new ArrayList<historyResponse>();

    public Historyadapter(Context mContext, List<historyResponse> categoryModels) {
        this.mContext = mContext;
        this.categoryModels = categoryModels;
    }


    @NonNull
    @Override
    public Historyadapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.history, viewGroup, false);
        return new Historyadapter.ViewHolder(view);
    }



    @Override
    public void onBindViewHolder(Historyadapter.ViewHolder holder, final int i) {
        final historyResponse categoryModel=categoryModels.get(i);


        holder.idproduct.setText(categoryModel.getProduct_name());
        holder.idtime.setText(categoryModel.getDate_added());
        holder.totalprice.setText(categoryModel.getPrice()+"  ₹");


//        Glide.with(mContext)
//                .load(categoryModel.getLogo())
//                .into(holder.image);
//

    }


    @Override
    public int getItemCount() {
        return categoryModels.size();
    }
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView idproduct,idtime,totalprice;


        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            idproduct=itemView.findViewById(R.id.idproduct);
            idtime=itemView.findViewById(R.id.idtime);
            totalprice=itemView.findViewById(R.id.totalprice);


        }
    }
}