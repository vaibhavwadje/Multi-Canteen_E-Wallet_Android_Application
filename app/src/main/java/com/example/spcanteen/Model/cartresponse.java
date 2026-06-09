package com.example.spcanteen.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class cartresponse {
    @SerializedName("message")
    @Expose
    private String message;

    public cartresponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
