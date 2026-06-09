package com.example.spcanteen.Api;


import com.example.spcanteen.Model.CategoryList;
import com.example.spcanteen.Model.CheckoutResponse;
import com.example.spcanteen.Model.Deleteres;
import com.example.spcanteen.Model.Productdetailslist;
import com.example.spcanteen.Model.RegisterResponse;
import com.example.spcanteen.Model.SellerList;
import com.example.spcanteen.Model.UserLoginResponse;
import com.example.spcanteen.Model.UserResponse;
import com.example.spcanteen.Model.WalletResponse;
import com.example.spcanteen.Model.cartlist;
import com.example.spcanteen.Model.cartresponse;
import com.example.spcanteen.Model.csliderlist;
import com.example.spcanteen.Model.deletresponse;
import com.example.spcanteen.Model.historylist;
import com.example.spcanteen.Model.mailsliderlist;
import com.example.spcanteen.Model.productlist;


import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;

public interface ApiService {
    @GET("view_seller.php")
    Call<SellerList> getallseller();

    @FormUrlEncoded
    @POST("login.php")
    Call<UserLoginResponse> userLogin(
            @Field("mobile") String mobile,
            @Field("password") String password

    );

    @GET("category_view.php")
    Call<CategoryList> getallcategory();

//    @FormUrlEncoded
//    @POST("register.php")
//    Call<RegisterResponse> userSignup(
//            @Field("name") String name,
//            @Field("email") String email,
//            @Field("mobile") String mobile,
//            @Field("password") String password,
//            @Field("s_id") String sid,
//            @Field("u_image") MultipartBody.Part u_image
//
//    );
@Multipart
@POST("register.php")
Call<RegisterResponse> userSignup(
        @Part("name") RequestBody name,
        @Part("email") RequestBody email,
        @Part("mobile") RequestBody mobile,
        @Part("password") RequestBody password,
        @Part("s_id") RequestBody sid,
        @Part MultipartBody.Part u_image
);
    @FormUrlEncoded
    @POST("seller_wise_product_view.php")
        // Replace with your actual endpoint
    Call<productlist> product(
            @Field("category_id") String category_id,
            @Field("seller_id") String seller_id);

    @FormUrlEncoded
    @POST("cart.php")
    Call<cartresponse> addcart(
            @Field("action") String action,
            @Field("user_id") String user_id,
            @Field("product_id") String product_id,
            @Field("qty") String qty,
            @Field("seller_id") String seller_id);


    @FormUrlEncoded
    @POST("cart.php")
    Call<cartlist> viewcart(
            @Field("action") String action,
            @Field("user_id") String user_id);

    //@Field("seller_id") String seller_id);
    @FormUrlEncoded
    @POST("cart.php")
    Call<deletresponse> deletorder(
            @Field("action") String action,
            @Field("user_id") String user_id,
            @Field("product_id") String product_id,
            @Field("seller_id") String seller_id

    );

    @FormUrlEncoded
    @POST("delete_seller_user.php")
    Call<Deleteres> deletecart(
            @Field("user_id") String user_id
    );

    @FormUrlEncoded
    @POST("user_wise_order.php")
    Call<historylist> historylist(
            @Field("user_id") String user_id
    );

    //    @FormUrlEncoded
//    @POST("profile.php")
//    Call<UserResponse> profile(
//            @Field("id") String id
//    );
    @FormUrlEncoded
    @POST("profile.php")
    // Replace with the correct endpoint
    Call<UserResponse> profile(@Field("id") String id);


    @FormUrlEncoded
    @POST("view_wallet.php")
    Call<WalletResponse> getWalletData(
            @Field("user_id") String user_id,
            @Field("seller_id") String seller_id
    );


    @FormUrlEncoded
    @POST("checkout.php")
    Call<CheckoutResponse> checkout(
            @Field("user_id") String user_id,
            @Field("seller_id") String seller_id,
            @Field("product_name") String product_name,
            @Field("price") String price,
            @Field("sub_total") String sub_total,
            @Field("schdule_time")String time,
            @Field("date_added")String datatime

    );

    @GET("view_slider.php")
    Call<mailsliderlist> mainslider();

    @GET("view_cslider.php")
    Call<csliderlist> cslider();



    @FormUrlEncoded
    @POST("product_details_view.php")
    Call<Productdetailslist> getdetails(
            @Field("id") String id
    );


}