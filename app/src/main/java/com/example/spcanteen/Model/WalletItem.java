package com.example.spcanteen.Model;

import com.google.gson.annotations.SerializedName;

public class WalletItem {
    @SerializedName("id")
    private String id;

    @SerializedName("name")
    private String name;

    @SerializedName("email")
    private String email;

    @SerializedName("balance")
    private String balance;

    @SerializedName("amount")
    private String amount;
    @SerializedName("total_amount")
    private String total_amount;

    @SerializedName("store_name")
    private String storeName;

    @SerializedName("logo")
    private String logo;

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getBalance() {
        return balance;
    }

    public String getAmount() {
        return amount;
    }

    public String getTotal_amount() {
        return total_amount;
    }

    public String getStoreName() {
        return storeName;
    }

    public String getLogo() {
        return logo;
    }
}
