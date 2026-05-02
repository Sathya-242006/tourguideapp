package com.example.tourguideapp;

import java.io.Serializable;

public class Place implements Serializable {
    private String name;
    private String location;
    private String description;
    private int imageResourceId;
    private String bestTime;

    public Place(String name, String location, String description, int imageResourceId, String bestTime) {
        this.name = name;
        this.location = location;
        this.description = description;
        this.imageResourceId = imageResourceId;
        this.bestTime = bestTime;
    }

    public String getName() { return name; }
    public String getLocation() { return location; }
    public String getDescription() { return description; }
    public int getImageResourceId() { return imageResourceId; }
    public String getBestTime() { return bestTime; }
}
