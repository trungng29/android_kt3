package com.example.appkt3.model;

public class Singer {
    private int id;
    private String name;        // Tên ca sĩ
    private String imageUrl;    // Ảnh (nếu có)
    private String info;        // Thông tin thêm

    public Singer() {}

    public Singer(int id, String name, String imageUrl, String info) {
        this.id = id;
        this.name = name;
        this.imageUrl = imageUrl;
        this.info = info;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getInfo() { return info; }
    public void setInfo(String info) { this.info = info; }

    @Override
    public String toString() {
        return name;
    }
}
