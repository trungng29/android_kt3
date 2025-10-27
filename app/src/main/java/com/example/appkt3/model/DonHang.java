package com.example.appkt3.model;

public class DonHang {
    private int id;
    private int sachId;
    private int khachHangId;
    private String ngayDatHang;
    private int soLuong;
    private double thanhTien;

    // Các thông tin bổ sung để hiển thị, không có trong bảng DonHang
    private String tenSach;

    public DonHang() {
    }

    public DonHang(int id, int sachId, int khachHangId, String ngayDatHang, int soLuong, double thanhTien) {
        this.id = id;
        this.sachId = sachId;
        this.khachHangId = khachHangId;
        this.ngayDatHang = ngayDatHang;
        this.soLuong = soLuong;
        this.thanhTien = thanhTien;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getSachId() {
        return sachId;
    }

    public void setSachId(int sachId) {
        this.sachId = sachId;
    }

    public int getKhachHangId() {
        return khachHangId;
    }

    public void setKhachHangId(int khachHangId) {
        this.khachHangId = khachHangId;
    }

    public String getNgayDatHang() {
        return ngayDatHang;
    }

    public void setNgayDatHang(String ngayDatHang) {
        this.ngayDatHang = ngayDatHang;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getThanhTien() {
        return thanhTien;
    }

    public void setThanhTien(double thanhTien) {
        this.thanhTien = thanhTien;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }
}
