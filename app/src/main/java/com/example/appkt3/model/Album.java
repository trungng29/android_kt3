package com.example.appkt3.model;

public class Album {
    private int id;
    private String title;           // Tên album
    private String releaseDate;     // Ngày phát hành (có thể dùng String cho đơn giản)
    private int songCount;          // Số lượng bài hát

    public Album() {}

    public Album(int id, String title, String releaseDate, int songCount) {
        this.id = id;
        this.title = title;
        this.releaseDate = releaseDate;
        this.songCount = songCount;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getReleaseDate() { return releaseDate; }
    public void setReleaseDate(String releaseDate) { this.releaseDate = releaseDate; }

    public int getSongCount() { return songCount; }
    public void setSongCount(int songCount) { this.songCount = songCount; }

    @Override
    public String toString() {
        return title;
    }
}