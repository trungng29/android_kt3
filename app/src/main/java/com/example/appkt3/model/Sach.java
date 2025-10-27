package com.example.appkt3.model;

import java.io.Serializable;

public class Sach implements Serializable {
    private int id;
    private String tenSach;
    private String tacGia;
    private double gia;
    private String theLoai;

    public Sach() {
    }

    public Sach(int id, String tenSach, String tacGia, double gia, String theLoai) {
        this.id = id;
        this.tenSach = tenSach;
        this.tacGia = tacGia;
        this.gia = gia;
        this.theLoai = theLoai;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public String getTacGia() {
        return tacGia;
    }

    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public String getTheLoai() {
        return theLoai;
    }

    public void setTheLoai(String theLoai) {
        this.theLoai = theLoai;
    }

    // Dùng cho Spinner
    @Override
    public String toString() {
        return tenSach;
    }
}
