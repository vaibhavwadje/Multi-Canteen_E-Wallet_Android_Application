package com.example.spcanteen.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class WalletResponse {
    @SerializedName("message")
    private String message;

    @SerializedName("amount")
    private List<WalletItem> amount;

    public String getMessage() {
        return message;
    }

    public List<WalletItem> getAmount() {
        return amount;
    }
}