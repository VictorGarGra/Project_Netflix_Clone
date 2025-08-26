package com.example.netflix_clone.Models;

public class SeriesModel {

    String name,thumb,sinopsis,category,id,videoUrl;

    public SeriesModel() {
    }

    public SeriesModel(String name, String thumb, String sinopsis, String category, String id, String videoUrl) {
        this.name = name;
        this.thumb = thumb;
        this.sinopsis = sinopsis;
        this.category = category;
        this.id = id;
        this.videoUrl = videoUrl;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getThumb() {
        return thumb;
    }

    public void setThumb(String thumb) {
        this.thumb = thumb;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }
}
