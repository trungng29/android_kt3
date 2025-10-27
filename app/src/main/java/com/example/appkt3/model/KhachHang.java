package com.example.appkt3.model;

import java.io.Serializable;

public class KhachHang implements Serializable {
    private int id;
    private String hoTen;
    private String dienThoai;
    private String email;

    public KhachHang() {
    }

    public KhachHang(int id, String hoTen, String dienThoai, String email) {
        this.id = id;
        this.hoTen = hoTen;
        this.dienThoai = dienThoai;
        this.email = email;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getDienThoai() {
        return dienThoai;
    }

    public void setDienThoai(String dienThoai) {
        this.dienThoai = dienThoai;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Dùng cho Spinner
    @Override
    public String toString() {
        return hoTen;
    }
}
