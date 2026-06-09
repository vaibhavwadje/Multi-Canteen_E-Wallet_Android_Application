package com.example.spcanteen.Model;

public class CategoryResponse {
    private String id;
    private String row_order;
    private String name;

    private String slug;

    private String subtitle;

    private String image;
    private String status;

    private String product_rating;
    private String web_image;

    public CategoryResponse(String id, String row_order, String name, String slug, String subtitle, String image, String status, String product_rating, String web_image) {
        this.id = id;
        this.row_order = row_order;
        this.name = name;
        this.slug = slug;
        this.subtitle = subtitle;
        this.image = image;
        this.status = status;
        this.product_rating = product_rating;
        this.web_image = web_image;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getRow_order() {
        return row_order;
    }

    public void setRow_order(String row_order) {
        this.row_order = row_order;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public void setSubtitle(String subtitle) {
        this.subtitle = subtitle;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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
}
