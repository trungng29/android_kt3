package com.example.appkt3.model;

public class Song {
    private int id;                 // Mã bài hát (tự tăng)
    private String title;           // Tên bài hát
    private Singer singer;          // Ca sĩ
    private Album album;            // Album
    private String genre;           // Thể loại (country, blues, rock, pop, ...)
    private boolean favorite;       // Yêu thích hay không

    public Song() {}

    public Song(int id, String title, Singer singer, Album album, String genre, boolean favorite) {
        this.id = id;
        this.title = title;
        this.singer = singer;
        this.album = album;
        this.genre = genre;
        this.favorite = favorite;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Singer getSinger() { return singer; }
    public void setSinger(Singer singer) { this.singer = singer; }

    public Album getAlbum() { return album; }
    public void setAlbum(Album album) { this.album = album; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public boolean isFavorite() { return favorite; }
    public void setFavorite(boolean favorite) { this.favorite = favorite; }

    @Override
    public String toString() {
        return title + " - " + (singer != null ? singer.getName() : "Không rõ");
    }
}