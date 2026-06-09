package com.example.spcanteen.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Productdetailslist {
    private String message;
    @SerializedName("Docter List")
    @Expose
    private List<productdetailsresponse> categorylist ;


    public Productdetailslist(){

    }

    public Productdetailslist(String message, List<productdetailsresponse> categorylist) {
        this.message = message;
        this.categorylist = categorylist;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<productdetailsresponse> getCategorylist() {
        return categorylist;
    }

    public void setCategorylist(List<productdetailsresponse> categorylist) {
        this.categorylist = categorylist;
    }
}
