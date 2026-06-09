package com.example.spcanteen.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class mailsliderlist {

    private String message;
    @SerializedName("View seller List")
    @Expose
    private List<mailsliderlistresponse> categorylist ;


    public mailsliderlist(){

    }

    public mailsliderlist(String message, List<mailsliderlistresponse> categorylist) {
        this.message = message;
        this.categorylist = categorylist;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<mailsliderlistresponse> getCategorylist() {
        return categorylist;
    }

    public void setCategorylist(List<mailsliderlistresponse> categorylist) {
        this.categorylist = categorylist;
    }
}
