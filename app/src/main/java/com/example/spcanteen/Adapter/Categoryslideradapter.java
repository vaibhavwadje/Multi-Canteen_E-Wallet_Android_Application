package com.example.spcanteen.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.spcanteen.Model.mailsliderlistresponse;
import com.example.spcanteen.R;

import java.util.List;

public class Categoryslideradapter  extends RecyclerView.Adapter<Categoryslideradapter.ViewHolder> {
    private Context context;
    private List<mailsliderlistresponse> imageList;

    public Categoryslideradapter(Context context, List<mailsliderlistresponse> imageList) {
        this.context = context;
        this.imageList = imageList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_slider, parent, false);

        // Ensure each item takes the full size of ViewPager2
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = ViewGroup.LayoutParams.MATCH_PARENT;
        layoutParams.height = ViewGroup.LayoutParams.MATCH_PARENT;
        view.setLayoutParams(layoutParams);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String img = imageList.get(position).getImage();
       // Toast.makeText(context, img, Toast.LENGTH_SHORT).show();
        String path = "https://canteen.mycloudspace.in/";
        Glide.with(context)
                .load(path+imageList.get(position).getImage())
                .into(holder.imageView);
    }

    @Override
    public int getItemCount() {
        return imageList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageView);
        }
    }
}
