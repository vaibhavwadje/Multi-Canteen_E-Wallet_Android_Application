package com.example.spcanteen.Model;

public class ProductResponse {
    private String id;
    private String name;
    private String store_name;
    private String slug;
    private String email;
    private String mobile;
    private String password;
    private String balance;
    private String store_url;
    private String logo;
    private String store_description;
    private String street;
    private String pincode_id;
    private String city_id;
    private String state;
    private String categories;
    private String account_number;
    private String bank_ifsc_code;
    private String account_name;
    private String bank_name;
    private String commission;
    private String status;
    private String last_updated;
    private String date_created;
    private String require_products_approval;
    private String fcm_id;
    private String national_identity_card;
    private String address_proof;
    private String pan_number;
    private String tax_name;
    private String tax_number;
    private String customer_privacy;
    private String latitude;
    private String longitude;
    private String forgot_password_code;
    private String view_order_otp;
    private String assign_delivery_boy;
    private String seller_id;
    private String row_order;
    private String tax_id;
    private String category_id;
    private String subcategory_id;
    private String indicator;
    private String manufacturer;
    private String made_in;
    private String return_status;
    private String cancelable_status;
    private String till_status;
    private String image;
    private String other_images;
    private String description;
    private String date_added;
    private String is_approved;
    private String return_days;
    private String type;
    private String pincodes;
    private String cod_allowed;
    private String total_allowed_quantity;
    private String standard_shipping;
    private String pickup_location;
    private String subtitle;
    private String product_rating;
    private String web_image;
    private String product_id;
    private String measurement;
    private String measurement_unit_id;
    private String price;
    private String discounted_price;
    private String serve_for;
    private String stock;
    private String stock_unit_id;
    private String images;
    private String weight;
    private String height;
    private String length;
    private String breadth;
    private String hsn_code;

    public ProductResponse(String id, String name, String store_name, String slug, String email, String mobile, String password, String balance, String store_url, String logo, String store_description, String street, String pincode_id, String city_id, String state, String categories, String account_number, String bank_ifsc_code, String account_name, String bank_name, String commission, String status, String last_updated, String date_created, String require_products_approval, String fcm_id, String national_identity_card, String address_proof, String pan_number, String tax_name, String tax_number, String customer_privacy, String latitude, String longitude, String forgot_password_code, String view_order_otp, String assign_delivery_boy, String seller_id, String row_order, String tax_id, String category_id, String subcategory_id, String indicator, String manufacturer, String made_in, String return_status, String cancelable_status, String till_status, String image, String other_images, String description, String date_added, String is_approved, String return_days, String type, String pincodes, String cod_allowed, String total_allowed_quantity, String standard_shipping, String pickup_location, String subtitle, String product_rating, String web_image, String product_id, String measurement, String measurement_unit_id, String price, String discounted_price, String serve_for, String stock, String stock_unit_id, String images, String weight, String height, String length, String breadth, String hsn_code) {
        this.id = id;
        this.name = name;
        this.store_name = store_name;
        this.slug = slug;
        this.email = email;
        this.mobile = mobile;
        this.password = password;
        this.balance = balance;
        this.store_url = store_url;
        this.logo = logo;
        this.store_description = store_description;
        this.street = street;
        this.pincode_id = pincode_id;
        this.city_id = city_id;
        this.state = state;
        this.categories = categories;
        this.account_number = account_number;
        this.bank_ifsc_code = bank_ifsc_code;
        this.account_name = account_name;
        this.bank_name = bank_name;
        this.commission = commission;
        this.status = status;
        this.last_updated = last_updated;
        this.date_created = date_created;
        this.require_products_approval = require_products_approval;
        this.fcm_id = fcm_id;
        this.national_identity_card = national_identity_card;
        this.address_proof = address_proof;
        this.pan_number = pan_number;
        this.tax_name = tax_name;
        this.tax_number = tax_number;
        this.customer_privacy = customer_privacy;
        this.latitude = latitude;
        this.longitude = longitude;
        this.forgot_password_code = forgot_password_code;
        this.view_order_otp = view_order_otp;
        this.assign_delivery_boy = assign_delivery_boy;
        this.seller_id = seller_id;
        this.row_order = row_order;
        this.tax_id = tax_id;
        this.category_id = category_id;
        this.subcategory_id = subcategory_id;
        this.indicator = indicator;
        this.manufacturer = manufacturer;
        this.made_in = made_in;
        this.return_status = return_status;
        this.cancelable_status = cancelable_status;
        this.till_status = till_status;
        this.image = image;
        this.other_images = other_images;
        this.description = description;
        this.date_added = date_added;
        this.is_approved = is_approved;
        this.return_days = return_days;
        this.type = type;
        this.pincodes = pincodes;
        this.cod_allowed = cod_allowed;
        this.total_allowed_quantity = total_allowed_quantity;
        this.standard_shipping = standard_shipping;
        this.pickup_location = pickup_location;
        this.subtitle = subtitle;
        this.product_rating = product_rating;
        this.web_image = web_image;
        this.product_id = product_id;
        this.measurement = measurement;
        this.measurement_unit_id = measurement_unit_id;
        this.price = price;
        this.discounted_price = discounted_price;
        this.serve_for = serve_for;
        this.stock = stock;
        this.stock_unit_id = stock_unit_id;
        this.images = images;
        this.weight = weight;
        this.height = height;
        this.length = length;
        this.breadth = breadth;
        this.hsn_code = hsn_code;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStore_name() {
        return store_name;
    }

    public void setStore_name(String store_name) {
        this.store_name = store_name;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public String getBalance() {
        return balance;
    }

    public void setBalance(String balance) {
        this.balance = balance;
    }

    public String getStore_url() {
        return store_url;
    }

    public void setStore_url(String store_url) {
        this.store_url = store_url;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getStore_description() {
        return store_description;
    }

    public void setStore_description(String store_description) {
        this.store_description = store_description;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getPincode_id() {
        return pincode_id;
    }

    public void setPincode_id(String pincode_id) {
        this.pincode_id = pincode_id;
    }

    public String getCity_id() {
        return city_id;
    }

    public void setCity_id(String city_id) {
        this.city_id = city_id;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCategories() {
        return categories;
    }

    public void setCategories(String categories) {
        this.categories = categories;
    }

    public String getAccount_number() {
        return account_number;
    }

    public void setAccount_number(String account_number) {
        this.account_number = account_number;
    }

    public String getBank_ifsc_code() {
        return bank_ifsc_code;
    }

    public void setBank_ifsc_code(String bank_ifsc_code) {
        this.bank_ifsc_code = bank_ifsc_code;
    }

    public String getAccount_name() {
        return account_name;
    }

    public void setAccount_name(String account_name) {
        this.account_name = account_name;
    }

    public String getBank_name() {
        return bank_name;
    }

    public void setBank_name(String bank_name) {
        this.bank_name = bank_name;
    }

    public String getCommission() {
        return commission;
    }

    public void setCommission(String commission) {
        this.commission = commission;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLast_updated() {
        return last_updated;
    }

    public void setLast_updated(String last_updated) {
        this.last_updated = last_updated;
    }

    public String getDate_created() {
        return date_created;
    }

    public void setDate_created(String date_created) {
        this.date_created = date_created;
    }

    public String getRequire_products_approval() {
        return require_products_approval;
    }

    public void setRequire_products_approval(String require_products_approval) {
        this.require_products_approval = require_products_approval;
    }

    public String getFcm_id() {
        return fcm_id;
    }

    public void setFcm_id(String fcm_id) {
        this.fcm_id = fcm_id;
    }

    public String getNational_identity_card() {
        return national_identity_card;
    }

    public void setNational_identity_card(String national_identity_card) {
        this.national_identity_card = national_identity_card;
    }

    public String getAddress_proof() {
        return address_proof;
    }

    public void setAddress_proof(String address_proof) {
        this.address_proof = address_proof;
    }

    public String getPan_number() {
        return pan_number;
    }

    public void setPan_number(String pan_number) {
        this.pan_number = pan_number;
    }

    public String getTax_name() {
        return tax_name;
    }

    public void setTax_name(String tax_name) {
        this.tax_name = tax_name;
    }

    public String getTax_number() {
        return tax_number;
    }

    public void setTax_number(String tax_number) {
        this.tax_number = tax_number;
    }

    public String getCustomer_privacy() {
        return customer_privacy;
    }

    public void setCustomer_privacy(String customer_privacy) {
        this.customer_privacy = customer_privacy;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getForgot_password_code() {
        return forgot_password_code;
    }

    public void setForgot_password_code(String forgot_password_code) {
        this.forgot_password_code = forgot_password_code;
    }

    public String getView_order_otp() {
        return view_order_otp;
    }

    public void setView_order_otp(String view_order_otp) {
        this.view_order_otp = view_order_otp;
    }

    public String getAssign_delivery_boy() {
        return assign_delivery_boy;
    }

    public void setAssign_delivery_boy(String assign_delivery_boy) {
        this.assign_delivery_boy = assign_delivery_boy;
    }

    public String getSeller_id() {
        return seller_id;
    }

    public void setSeller_id(String seller_id) {
        this.seller_id = seller_id;
    }

    public String getRow_order() {
        return row_order;
    }

    public void setRow_order(String row_order) {
        this.row_order = row_order;
    }

    public String getTax_id() {
        return tax_id;
    }

    public void setTax_id(String tax_id) {
        this.tax_id = tax_id;
    }

    public String getCategory_id() {
        return category_id;
    }

    public void setCategory_id(String category_id) {
        this.category_id = category_id;
    }

    public String getSubcategory_id() {
        return subcategory_id;
    }

    public void setSubcategory_id(String subcategory_id) {
        this.subcategory_id = subcategory_id;
    }

    public String getIndicator() {
        return indicator;
    }

    public void setIndicator(String indicator) {
        this.indicator = indicator;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getMade_in() {
        return made_in;
    }

    public void setMade_in(String made_in) {
        this.made_in = made_in;
    }

    public String getReturn_status() {
        return return_status;
    }

    public void setReturn_status(String return_status) {
        this.return_status = return_status;
    }

    public String getCancelable_status() {
        return cancelable_status;
    }

    public void setCancelable_status(String cancelable_status) {
        this.cancelable_status = cancelable_status;
    }

    public String getTill_status() {
        return till_status;
    }

    public void setTill_status(String till_status) {
        this.till_status = till_status;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getOther_images() {
        return other_images;
    }

    public void setOther_images(String other_images) {
        this.other_images = other_images;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate_added() {
        return date_added;
    }

    public void setDate_added(String date_added) {
        this.date_added = date_added;
    }

    public String getIs_approved() {
        return is_approved;
    }

    public void setIs_approved(String is_approved) {
        this.is_approved = is_approved;
    }

    public String getReturn_days() {
        return return_days;
    }

    public void setReturn_days(String return_days) {
        this.return_days = return_days;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPincodes() {
        return pincodes;
    }

    public void setPincodes(String pincodes) {
        this.pincodes = pincodes;
    }

    public String getCod_allowed() {
        return cod_allowed;
    }

    public void setCod_allowed(String cod_allowed) {
        this.cod_allowed = cod_allowed;
    }

    public String getTotal_allowed_quantity() {
        return total_allowed_quantity;
    }

    public void setTotal_allowed_quantity(String total_allowed_quantity) {
        this.total_allowed_quantity = total_allowed_quantity;
    }

    public String getStandard_shipping() {
        return standard_shipping;
    }

    public void setStandard_shipping(String standard_shipping) {
        this.standard_shipping = standard_shipping;
    }

    public String getPickup_location() {
        return pickup_location;
    }

    public void setPickup_location(String pickup_location) {
        this.pickup_location = pickup_location;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public String getProduct_rating() {
        return product_rating;
    }

    public void setProduct_rating(String product_rating) {
        this.product_rating = product_rating;
    }

    public String getWeb_image() {
        return web_image;
    }

    public void setWeb_image(String web_image) {
        this.web_image = web_image;
    }

    public String getProduct_id() {
        return product_id;
    }

    public void setProduct_id(String product_id) {
        this.product_id = product_id;
    }

    public String getMeasurement() {
        return measurement;
    }

    public void setMeasurement(String measurement) {
        this.measurement = measurement;
    }

    public String getMeasurement_unit_id() {
        return measurement_unit_id;
    }

    public void setMeasurement_unit_id(String measurement_unit_id) {
        this.measurement_unit_id = measurement_unit_id;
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

    public String getServe_for() {
        return serve_for;
    }

    public void setServe_for(String serve_for) {
        this.serve_for = serve_for;
    }

    public String getStock() {
        return stock;
    }

    public void setStock(String stock) {
        this.stock = stock;
    }

    public String getStock_unit_id() {
        return stock_unit_id;
    }

    public void setStock_unit_id(String stock_unit_id) {
        this.stock_unit_id = stock_unit_id;
    }

    public String getImages() {
        return images;
    }

    public void setImages(String images) {
        this.images = images;
    }

    public String getWeight() {
        return weight;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public String getHeight() {
        return height;
    }

    public void setHeight(String height) {
        this.height = height;
    }

    public String getLength() {
        return length;
    }

    public void setLength(String length) {
        this.length = length;
    }

    public String getBreadth() {
        return breadth;
    }

    public void setBreadth(String breadth) {
        this.breadth = breadth;
    }

    public String getHsn_code() {
        return hsn_code;
    }

    public void setHsn_code(String hsn_code) {
        this.hsn_code = hsn_code;
    }
}