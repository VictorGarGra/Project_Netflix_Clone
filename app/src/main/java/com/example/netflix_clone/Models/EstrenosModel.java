package com.example.netflix_clone.Models;

public class EstrenosModel {


    String day,month,image,sinopsis;

    public EstrenosModel() {
    }

    public EstrenosModel(String day, String month, String image, String sinopsis) {
        this.day = day;
        this.month = month;
        this.image = image;
        this.sinopsis = sinopsis;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }
}
