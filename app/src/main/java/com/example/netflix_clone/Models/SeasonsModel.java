package com.example.netflix_clone.Models;

public class SeasonsModel {


    String caps, temp, id;

    public SeasonsModel() {
    }

    public SeasonsModel(String caps, String temp, String id) {
        this.caps = caps;
        this.temp = temp;
        this.id = id;
    }

    public String getCaps() {
        return caps;
    }

    public void setCaps(String caps) {
        this.caps = caps;
    }

    public String getTemp() {
        return temp;
    }

    public void setTemp(String temp) {
        this.temp = temp;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
