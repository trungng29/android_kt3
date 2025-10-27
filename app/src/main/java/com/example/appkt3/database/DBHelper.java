package com.example.appkt3.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.appkt3.model.DonHang;
import com.example.appkt3.model.KhachHang;
import com.example.appkt3.model.Sach;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "quanlybansach.db";
    private static final int DATABASE_VERSION = 1;

    // Bảng Sách
    private static final String TABLE_SACH = "sach";
    private static final String COLUMN_SACH_ID = "id";
    private static final String COLUMN_SACH_TEN = "ten_sach";
    private static final String COLUMN_SACH_TACGIA = "tac_gia";
    private static final String COLUMN_SACH_GIA = "gia";
    private static final String COLUMN_SACH_THELOAI = "the_loai";

    // Bảng Khách hàng
    private static final String TABLE_KHACHHANG = "khach_hang";
    private static final String COLUMN_KH_ID = "id";
    private static final String COLUMN_KH_TEN = "ho_ten";
    private static final String COLUMN_KH_DIENTHOAI = "dien_thoai";
    private static final String COLUMN_KH_EMAIL = "email";

    // Bảng Đơn hàng
    private static final String TABLE_DONHANG = "don_hang";
    private static final String COLUMN_DH_ID = "id";
    private static final String COLUMN_DH_SACH_ID = "sach_id";
    private static final String COLUMN_DH_KH_ID = "khach_hang_id";
    private static final String COLUMN_DH_NGAYDAT = "ngay_dat";
    private static final String COLUMN_DH_SOLUONG = "so_luong";
    private static final String COLUMN_DH_THANHTIEN = "thanh_tien";


    public DBHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_TABLE_SACH = "CREATE TABLE " + TABLE_SACH + "("
                + COLUMN_SACH_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_SACH_TEN + " TEXT,"
                + COLUMN_SACH_TACGIA + " TEXT,"
                + COLUMN_SACH_GIA + " REAL,"
                + COLUMN_SACH_THELOAI + " TEXT" + ")";
        db.execSQL(CREATE_TABLE_SACH);

        String CREATE_TABLE_KHACHHANG = "CREATE TABLE " + TABLE_KHACHHANG + "("
                + COLUMN_KH_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_KH_TEN + " TEXT,"
                + COLUMN_KH_DIENTHOAI + " TEXT,"
                + COLUMN_KH_EMAIL + " TEXT" + ")";
        db.execSQL(CREATE_TABLE_KHACHHANG);

        String CREATE_TABLE_DONHANG = "CREATE TABLE " + TABLE_DONHANG + "("
                + COLUMN_DH_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMN_DH_SACH_ID + " INTEGER,"
                + COLUMN_DH_KH_ID + " INTEGER,"
                + COLUMN_DH_NGAYDAT + " TEXT,"
                + COLUMN_DH_SOLUONG + " INTEGER,"
                + COLUMN_DH_THANHTIEN + " REAL,"
                + "FOREIGN KEY(" + COLUMN_DH_SACH_ID + ") REFERENCES " + TABLE_SACH + "(" + COLUMN_SACH_ID + "),"
                + "FOREIGN KEY(" + COLUMN_DH_KH_ID + ") REFERENCES " + TABLE_KHACHHANG + "(" + COLUMN_KH_ID + ")" + ")";
        db.execSQL(CREATE_TABLE_DONHANG);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DONHANG);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SACH);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_KHACHHANG);
        onCreate(db);
    }

    // --- Các phương thức cho bảng Sách ---
    public long insertSach(Sach sach) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_SACH_TEN, sach.getTenSach());
        values.put(COLUMN_SACH_TACGIA, sach.getTacGia());
        values.put(COLUMN_SACH_GIA, sach.getGia());
        values.put(COLUMN_SACH_THELOAI, sach.getTheLoai());
        long id = db.insert(TABLE_SACH, null, values);
        db.close();
        return id;
    }

    public List<Sach> getAllSach() {
        List<Sach> sachList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_SACH;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                Sach sach = new Sach();
                sach.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SACH_ID)));
                sach.setTenSach(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SACH_TEN)));
                sach.setTacGia(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SACH_TACGIA)));
                sach.setGia(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_SACH_GIA)));
                sach.setTheLoai(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SACH_THELOAI)));
                sachList.add(sach);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return sachList;
    }

    // --- Các phương thức cho bảng Khách hàng ---
    public long insertKhachHang(KhachHang khachHang) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_KH_TEN, khachHang.getHoTen());
        values.put(COLUMN_KH_DIENTHOAI, khachHang.getDienThoai());
        values.put(COLUMN_KH_EMAIL, khachHang.getEmail());
        long id = db.insert(TABLE_KHACHHANG, null, values);
        db.close();
        return id;
    }

    public List<KhachHang> getAllKhachHang() {
        List<KhachHang> khachHangList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_KHACHHANG;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.moveToFirst()) {
            do {
                KhachHang khachHang = new KhachHang();
                khachHang.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_KH_ID)));
                khachHang.setHoTen(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_KH_TEN)));
                khachHang.setDienThoai(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_KH_DIENTHOAI)));
                khachHang.setEmail(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_KH_EMAIL)));
                khachHangList.add(khachHang);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return khachHangList;
    }

    // --- Các phương thức cho bảng Đơn hàng ---
    public long insertDonHang(DonHang donHang) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_DH_SACH_ID, donHang.getSachId());
        values.put(COLUMN_DH_KH_ID, donHang.getKhachHangId());
        values.put(COLUMN_DH_NGAYDAT, donHang.getNgayDatHang());
        values.put(COLUMN_DH_SOLUONG, donHang.getSoLuong());
        values.put(COLUMN_DH_THANHTIEN, donHang.getThanhTien());
        long id = db.insert(TABLE_DONHANG, null, values);
        db.close();
        return id;
    }

    public List<DonHang> getDonHangByKhachHangId(int khachHangId) {
        List<DonHang> donHangList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String query = "SELECT dh.*, s." + COLUMN_SACH_TEN + " FROM " + TABLE_DONHANG + " dh "
                + " INNER JOIN " + TABLE_SACH + " s ON dh." + COLUMN_DH_SACH_ID + " = s." + COLUMN_SACH_ID
                + " WHERE dh." + COLUMN_DH_KH_ID + " = ?";

        Cursor cursor = db.rawQuery(query, new String[]{String.valueOf(khachHangId)});

        if (cursor.moveToFirst()) {
            do {
                DonHang donHang = new DonHang();
                donHang.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_DH_ID)));
                donHang.setSachId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_DH_SACH_ID)));
                donHang.setKhachHangId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_DH_KH_ID)));
                donHang.setNgayDatHang(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_DH_NGAYDAT)));
                donHang.setSoLuong(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_DH_SOLUONG)));
                donHang.setThanhTien(cursor.getDouble(cursor.getColumnIndexOrThrow(COLUMN_DH_THANHTIEN)));
                donHang.setTenSach(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SACH_TEN)));
                donHangList.add(donHang);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();

        // Sắp xếp theo yêu cầu: theo ngày, nếu trùng ngày thì giảm dần theo thành tiền
        final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        Collections.sort(donHangList, new Comparator<DonHang>() {
            @Override
            public int compare(DonHang o1, DonHang o2) {
                try {
                    Date date1 = sdf.parse(o1.getNgayDatHang());
                    Date date2 = sdf.parse(o2.getNgayDatHang());
                    int dateCompare = date1.compareTo(date2);
                    if (dateCompare != 0) {
                        return dateCompare;
                    }
                    // Nếu ngày trùng nhau, sắp xếp giảm dần theo thành tiền
                    return Double.compare(o2.getThanhTien(), o1.getThanhTien());
                } catch (ParseException e) {
                    e.printStackTrace();
                    return 0;
                }
            }
        });

        return donHangList;
    }
}

