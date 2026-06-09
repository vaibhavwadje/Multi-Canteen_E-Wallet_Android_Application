package com.example.spcanteen.Model;

import com.google.gson.annotations.SerializedName;

public class productdetailsresponse {
    @SerializedName("description")
    private String description;

    public productdetailsresponse(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
