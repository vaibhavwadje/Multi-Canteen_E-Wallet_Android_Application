package com.example.spcanteen.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ProfileList {


    private String message;
    @SerializedName("User List")
    @Expose
    private List<UserResponse> categorylist ;


    public ProfileList(){

    }

    public ProfileList(String message, List<UserResponse> categorylist) {
        this.message = message;
        this.categorylist = categorylist;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<UserResponse> getCategorylist() {
        return categorylist;
    }

    public void setCategorylist(List<UserResponse> categorylist) {
        this.categorylist = categorylist;
    }
}
