package com.example.netflix_clone.Models;

public class CapSeriesModel {
    String video, name;

    public CapSeriesModel() {
    }

    public CapSeriesModel(String video, String name) {
        this.video = video;
        this.name = name;
    }

    public String getVideo() {
        return video;
    }

    public void setVideo(String video) {
        this.video = video;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
