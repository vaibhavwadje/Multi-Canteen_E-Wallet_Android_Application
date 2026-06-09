package com.example.spcanteen.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class SellerList {


    private String message;
    @SerializedName("View seller List")
    @Expose
    private List<sellerResponse> categorylist ;


    public SellerList(){

    }

    public SellerList(String message, List<sellerResponse> categorylist) {
        this.message = message;
        this.categorylist = categorylist;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<sellerResponse> getCategorylist() {
        return categorylist;
    }

    public void setCategorylist(List<sellerResponse> categorylist) {
        this.categorylist = categorylist;
    }
}
