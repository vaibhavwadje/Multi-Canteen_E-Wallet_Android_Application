package com.example.spcanteen.Model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class UserLoginResponse {
    //    @SerializedName("status")
//    @Expose
//    private String status;
    @SerializedName("id")
    @Expose
    private String id;

    @SerializedName("message")
    @Expose
    private String message;


    @SerializedName("mobile")
    @Expose
    private String mobile;


    @SerializedName("password")
    @Expose
    private String password;
    @SerializedName("country_code")
    @Expose
    private String country_code;

    @SerializedName("email")
    @Expose
    private String email;

    @SerializedName("name")
    @Expose
    private String name;

    @SerializedName("profile")
    @Expose
    private String profile;
    @SerializedName("balance")
    @Expose
    private String balance;
    @SerializedName("referral_code")
    @Expose
    private String referral_code;
    @SerializedName("friends_code")
    @Expose
    private String friends_code;
    @SerializedName("fcm_id")
    @Expose
    private String fcm_id;
    @SerializedName("status")
    @Expose
    private String status;
    @SerializedName("created_at")
    @Expose
    private String created_at;
    @SerializedName("u_image")
    @Expose
    private String u_image;
    @SerializedName("s_id")
    @Expose
    private String s_id;

    public UserLoginResponse(String id, String message, String mobile, String password, String country_code, String email, String name, String profile, String balance, String referral_code, String friends_code, String fcm_id, String status, String created_at, String u_image, String s_id) {
        this.id = id;
        this.message = message;
        this.mobile = mobile;
        this.password = password;
        this.country_code = country_code;
        this.email = email;
        this.name = name;
        this.profile = profile;
        this.balance = balance;
        this.referral_code = referral_code;
        this.friends_code = friends_code;
        this.fcm_id = fcm_id;
        this.status = status;
        this.created_at = created_at;
        this.u_image = u_image;
        this.s_id = s_id;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCountry_code() {
        return country_code;
    }

    public void setCountry_code(String country_code) {
        this.country_code = country_code;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getProfile() {
        return profile;
    }

    public void setProfile(String profile) {
        this.profile = profile;
    }

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getReferral_code() {
        return referral_code;
    }

    public void setReferral_code(String referral_code) {
        this.referral_code = referral_code;
    }

    public String getFriends_code() {
        return friends_code;
    }

    public void setFriends_code(String friends_code) {
        this.friends_code = friends_code;
    }

    public String getFcm_id() {
        return fcm_id;
    }

    public void setFcm_id(String fcm_id) {
        this.fcm_id = fcm_id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCreated_at() {
        return created_at;
    }

    public void setCreated_at(String created_at) {
        this.created_at = created_at;
    }

    public String getU_image() {
        return u_image;
    }

    public void setU_image(String u_image) {
        this.u_image = u_image;
    }

    public String getS_id() {
        return s_id;
    }

    public void setS_id(String s_id) {
        this.s_id = s_id;
    }
}