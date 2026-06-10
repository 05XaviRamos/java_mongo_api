package com.dam.uf3.mongo_api;

import org.bson.Document;
import org.json.JSONObject;

public class Album {
    private String id;
    private String artist;
    private String title;
    private String date;

    public Album() {
    }

    public Album(String artist, String title, String date) {
        this.artist = artist;
        this.title = title;
        this.date = date;
    }

    public Album(String id, String artist, String title, String date) {
        this.id = id;
        this.artist = artist;
        this.title = title;
        this.date = date;
    }

    public String getId() {
        return id;
    }

    public String getArtist() {
        return artist;
    }

    public String getTitle() {
        return title;
    }

    public String getDate() {
        return date;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String toJson() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("_id", this.id);
        jsonObject.put("title", this.title);
        jsonObject.put("artist", this.artist);
        jsonObject.put("date", this.date);
        return jsonObject.toString();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (id != null) sb.append("[").append(id).append("]\n");        
        sb.append(artist == null ? "<unknown artist>" : artist);
        sb.append(" - ");

        sb.append(title == null ? "<untitled>" : title);
        if (date != null) sb.append("\n").append(date).append("");
        sb.append("\n--------------------------------- ");

        return sb.toString();
    }
}
