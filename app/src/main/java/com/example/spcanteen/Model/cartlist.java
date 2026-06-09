package com.example.spcanteen.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class cartlist {

    private String message;
    @SerializedName("data")
    @Expose
    private List<cartListResponse> categorylist ;


    public cartlist(){

    }

    public cartlist(String message, List<cartListResponse> categorylist) {
        this.message = message;
        this.categorylist = categorylist;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<cartListResponse> getCategorylist() {
        return categorylist;
    }

    public void setCategorylist(List<cartListResponse> categorylist) {
        this.categorylist = categorylist;
    }
}

