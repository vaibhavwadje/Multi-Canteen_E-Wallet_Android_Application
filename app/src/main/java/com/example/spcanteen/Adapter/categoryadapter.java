package com.example.spcanteen.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.spcanteen.CanteenproductActivity;
import com.example.spcanteen.Fragment.Constants;
import com.example.spcanteen.Fragment.SessionManager;
import com.example.spcanteen.Model.CategoryResponse;

import com.example.spcanteen.Productactivity;
import com.example.spcanteen.R;

import java.util.ArrayList;
import java.util.List;

public class categoryadapter extends RecyclerView.Adapter<categoryadapter.ViewHolder>{

    private Context mContext;
    SessionManager sessionManager;
    List<CategoryResponse> categoryModels = new ArrayList<CategoryResponse>();

    public categoryadapter(Context mContext, List<CategoryResponse> categoryModels) {
        this.mContext = mContext;
        this.categoryModels = categoryModels;
    }


    @NonNull
    @Override
    public categoryadapter.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.row_grid_item, viewGroup, false);
        return new categoryadapter.ViewHolder(view);
    }



    @Override
    public void onBindViewHolder(categoryadapter.ViewHolder holder, final int i) {
        final CategoryResponse categoryModel=categoryModels.get(i);


        holder.text.setText(categoryModel.getName());


        Glide.with(mContext)
                .load(categoryModel.getImage())
                .into(holder.image);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sessionManager = new SessionManager(mContext);
                sessionManager.putStringData(Constants.CAT_ID,categoryModel.getId());

                Intent intent =new Intent(mContext, Productactivity.class);
                intent.putExtra("categoryid",categoryModel.getId());
                intent.putExtra("name",categoryModel.getName());
                intent.putExtra("Image",categoryModel.getImage());


                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                mContext.startActivity(intent);
            }
        });

    }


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