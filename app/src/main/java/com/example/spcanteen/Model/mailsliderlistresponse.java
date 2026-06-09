package com.example.spcanteen.Model;

public class mailsliderlistresponse {

    private String id;
    private String type;
    private String type_id;
    private String image;
    private String slider_url;
    private String date_added;

    public mailsliderlistresponse(String id, String type, String type_id, String image, String slider_url, String date_added) {
        this.id = id;
        this.type = type;
        this.type_id = type_id;
        this.image = image;
        this.slider_url = slider_url;
        this.date_added = date_added;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType_id() {
        return type_id;
    }

    public void setType_id(String type_id) {
        this.type_id = type_id;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getSlider_url() {
        return slider_url;
    }

    public void setSlider_url(String slider_url) {
        this.slider_url = slider_url;
    }

    public String getDate_added() {
        return date_added;
    }

    public void setDate_added(String date_added) {
        this.date_added = date_added;
    }
}
