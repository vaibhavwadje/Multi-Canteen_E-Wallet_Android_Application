package com.example.spcanteen.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class walletlist {


    private String message;
    @SerializedName("amount")
    @Expose
    private List<WalletResponse> walletlist ;


    public walletlist(){

    }

    public walletlist(String message, List<WalletResponse> walletlist) {
        this.message = message;
        this.walletlist = walletlist;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<WalletResponse> getWalletlist() {
        return walletlist;
    }

    public void setWalletlist(List<WalletResponse> walletlist) {
        this.walletlist = walletlist;
    }
}
