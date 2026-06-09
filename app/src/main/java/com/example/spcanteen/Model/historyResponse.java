package com.example.spcanteen.Model;

public class historyResponse {

    private String id;
    private String user_id;
    private String order_id;
    private String product_name;
    private String variant_name;
    private String product_variant_id;
    private String delivery_boy_id;
    private String quantity;
    private String price;
    private String discounted_price;
    private String tax_amount;
    private String tax_percentage;
    private String discount;
    private String sub_total;
    private String status;
    private String active_status;
    private String date_added;
    private String seller_id;
    private String is_credited;
    private String shipping_method;
    private String hsn_code;

    public historyResponse(String id, String user_id, String order_id, String product_name, String variant_name, String product_variant_id, String delivery_boy_id, String quantity, String price, String discounted_price, String tax_amount, String tax_percentage, String discount, String sub_total, String status, String active_status, String date_added, String seller_id, String is_credited, String shipping_method, String hsn_code) {
        this.id = id;
        this.user_id = user_id;
        this.order_id = order_id;
        this.product_name = product_name;
        this.variant_name = variant_name;
        this.product_variant_id = product_variant_id;
        this.delivery_boy_id = delivery_boy_id;
        this.quantity = quantity;
        this.price = price;
        this.discounted_price = discounted_price;
        this.tax_amount = tax_amount;
        this.tax_percentage = tax_percentage;
        this.discount = discount;
        this.sub_total = sub_total;
        this.status = status;
        this.active_status = active_status;
        this.date_added = date_added;
        this.seller_id = seller_id;
        this.is_credited = is_credited;
        this.shipping_method = shipping_method;
        this.hsn_code = hsn_code;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getOrder_id() {
        return order_id;
    }

    public void setOrder_id(String order_id) {
        this.order_id = order_id;
    }

    public String getProduct_name() {
        return product_name;
    }

    public void setProduct_name(String product_name) {
        this.product_name = product_name;
    }

    public String getVariant_name() {
        return variant_name;
    }

    public void setVariant_name(String variant_name) {
        this.variant_name = variant_name;
    }

    public String getProduct_variant_id() {
        return product_variant_id;
    }

    public void setProduct_variant_id(String product_variant_id) {
        this.product_variant_id = product_variant_id;
    }

    public String getDelivery_boy_id() {
        return delivery_boy_id;
    }

    public void setDelivery_boy_id(String delivery_boy_id) {
        this.delivery_boy_id = delivery_boy_id;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getDiscounted_price() {
        return discounted_price;
    }

    public void setDiscounted_price(String discounted_price) {
        this.discounted_price = discounted_price;
    }

    public String getTax_amount() {
        return tax_amount;
    }

    public void setTax_amount(String tax_amount) {
        this.tax_amount = tax_amount;
    }

    public String getTax_percentage() {
        return tax_percentage;
    }

    public void setTax_percentage(String tax_percentage) {
        this.tax_percentage = tax_percentage;
    }

    public String getDiscount() {
        return discount;
    }

    public void setDiscount(String discount) {
        this.discount = discount;
    }

    public String getSub_total() {
        return sub_total;
    }

    public void setSub_total(String sub_total) {
        this.sub_total = sub_total;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getActive_status() {
        return active_status;
    }

    public void setActive_status(String active_status) {
        this.active_status = active_status;
    }

    public String getDate_added() {
        return date_added;
    }

    public void setDate_added(String date_added) {
        this.date_added = date_added;
    }

    public String getSeller_id() {
        return seller_id;
    }

    public void setSeller_id(String seller_id) {
        this.seller_id = seller_id;
    }

    public String getIs_credited() {
        return is_credited;
    }

    public void setIs_credited(String is_credited) {
        this.is_credited = is_credited;
    }

    public String getShipping_method() {
        return shipping_method;
    }

    public void setShipping_method(String shipping_method) {
        this.shipping_method = shipping_method;
    }

    public String getHsn_code() {
        return hsn_code;
    }

    public void setHsn_code(String hsn_code) {
        this.hsn_code = hsn_code;
    }
}
