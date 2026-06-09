package com.example.spcanteen.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class historylist {

    private String message;
    @SerializedName("Order Items List")
    @Expose
    private List<historyResponse> categorylist ;


    public historylist(){

    }

    public historylist(String message, List<historyResponse> categorylist) {
        this.message = message;
        this.categorylist = categorylist;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<historyResponse> getCategorylist() {
        return categorylist;
    }

    public void setCategorylist(List<historyResponse> categorylist) {
        this.categorylist = categorylist;
    }
}
