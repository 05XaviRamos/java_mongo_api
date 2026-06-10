package com.dam.uf3.mongo_api;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

public class Model {

    private static final String APIURL = "http://localhost:3021";

    public Model() {
    }

    // INSERTAR
    public void inserirAlbum(Album album) {

        try {

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(APIURL + "/add"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(album.toJson()))
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println(response.body());

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    // OBTENIR TOTS ELS ÀLBUMS
    public List<Album> getAllAlbums() {

        List<Album> albums = new ArrayList<>();

        try {

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(APIURL + "/list"))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());
            JSONArray jsonArray = new JSONArray(response.body());

            for (int i = 0; i < jsonArray.length(); i++) {

                JSONObject obj = jsonArray.getJSONObject(i);

                Album album = new Album();

                album.setId(obj.getString("_id"));
                album.setTitle(obj.getString("title"));
                album.setArtist(obj.getString("artist"));
                album.setDate(obj.getString("date"));

                albums.add(album);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return albums;
    }

    // ACTUALITZAR
    public void updateAlbum(String id, Album album) {

        try {

            JSONObject body = new JSONObject();

            body.put("_id", id);

            JSONObject dades = new JSONObject();
            dades.put("title", album.getTitle());
            dades.put("artist", album.getArtist());
            dades.put("date", album.getDate());

            body.put("dades", dades);

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(APIURL + "/update"))
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(body.toString()))
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println(response.body());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ELIMINAR
    public void deleteAlbum(String id) {

        try {

            JSONObject body = new JSONObject();
            body.put("_id", id);

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(APIURL + "/delete"))
                    .header("Content-Type", "application/json")
                    .method("DELETE",
                            HttpRequest.BodyPublishers.ofString(body.toString()))
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println(response.body());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // FILTRAR PER DATES
    public List<Album> getAlbumByDate(String inici, String fi) {

        List<Album> albums = new ArrayList<>();

        try {

            String url = APIURL + "/list/" +
                    inici + "/" +
                    fi;

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            JSONArray jsonArray = new JSONArray(response.body());

            for (int i = 0; i < jsonArray.length(); i++) {

                JSONObject obj = jsonArray.getJSONObject(i);

                Album album = new Album();

                album.setId(obj.getString("_id"));
                album.setTitle(obj.getString("title"));
                album.setArtist(obj.getString("artist"));
                album.setDate(obj.getString("date"));

                albums.add(album);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return albums;
    }

    // FILTRAR PER TEXT AL TÍTOL
    public List<Album> getFilteredAlbum(String text) {

        List<Album> resultat = new ArrayList<>();

        for (Album album : getAllAlbums()) {

            if (album.getTitle()
                    .toLowerCase()
                    .contains(text.toLowerCase())) {

                resultat.add(album);
            }
        }

        return resultat;
    }
}