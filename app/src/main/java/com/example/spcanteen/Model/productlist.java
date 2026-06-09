package com.example.spcanteen.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class productlist {

    private String message;
    @SerializedName("Docter List")
    @Expose
    private List<ProductResponse> categorylist ;


    public productlist(){

    }

    public productlist(String message, List<ProductResponse> categorylist) {
        this.message = message;
        this.categorylist = categorylist;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<ProductResponse> getCategorylist() {
        return categorylist;
    }

    public void setCategorylist(List<ProductResponse> categorylist) {
        this.categorylist = categorylist;
    }
}
