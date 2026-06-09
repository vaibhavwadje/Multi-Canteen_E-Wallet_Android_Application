package com.example.spcanteen.Model;

public class sellerResponse {

    private String id;
    private String name;
    private String store_name;
    private String logo;

    public sellerResponse(String id, String name, String store_name, String logo) {
        this.id = id;
        this.name = name;
        this.store_name = store_name;
        this.logo = logo;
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

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }
}