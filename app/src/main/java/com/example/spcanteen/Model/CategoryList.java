package com.example.spcanteen.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class CategoryList {

    private String message;
    @SerializedName("Product List")
    @Expose
    private List<CategoryResponse> categorylist ;


    public CategoryList(){

    }

    public CategoryList(String message, List<CategoryResponse> categorylist) {
        this.message = message;
        this.categorylist = categorylist;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<CategoryResponse> getCategorylist() {
        return categorylist;
    }

    public void setCategorylist(List<CategoryResponse> categorylist) {
        this.categorylist = categorylist;
    }
}
