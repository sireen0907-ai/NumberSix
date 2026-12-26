package com.example.numbersix;

import java.io.Serializable;

public class Outfit implements Serializable {
    private String id;
    private String name;
    private String category;
    private String storeBrand;
    private String color;
    private String imageUrl;

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setColor(String color) {
        this.color = color;
    }
    public void setImageUrl(String imageUrl) {this.imageUrl=imageUrl;}

    public void setStoreBrand(String storeBrand) {
        this.storeBrand = storeBrand;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public String getCategory() {
        return category;
    }

    public String getStoreBrand() {
        return storeBrand;
    }
    public String getImageUrl(){return imageUrl;}
    public Outfit(){}
        public Outfit(String id, String name, String color, String category, String storeBrand, String imageUrl){
            this.id=id;
            this.name=name;
            this.color=color;
            this.category=category;
            this.storeBrand=storeBrand;
            this.imageUrl=imageUrl;
        }


}
