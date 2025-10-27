package com.example.appkt3.view;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.appkt3.R; // Cần import R để lấy ID
import com.example.appkt3.database.DBHelper; // Sửa lại đường dẫn import
import com.example.appkt3.model.DonHang;
import com.example.appkt3.model.KhachHang;
import com.example.appkt3.model.Sach;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

// Đổi tên class để khớp với tên file
public class AddActivity extends AppCompatActivity {

    // 1. Khai báo tất cả các View
    private Spinner spinnerSach;
    private Spinner spinnerKhachHang;
    private EditText edtNgayDat;
    private EditText edtSoLuong;
    private TextView tvThanhTien;
    private Button btnLuuDonHang;

    private DBHelper dbHelper;
    private List<Sach> sachList;
    private List<KhachHang> khachHangList;
    private Sach selectedSach;
    private KhachHang selectedKhachHang;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // 2. Sử dụng layout activity_add_order
        setContentView(R.layout.activity_add_order);

        // 3. Ánh xạ View bằng findViewById
        spinnerSach = findViewById(R.id.spinner_sach);
        spinnerKhachHang = findViewById(R.id.spinner_khach_hang);
        edtNgayDat = findViewById(R.id.edt_ngay_dat);
        edtSoLuong = findViewById(R.id.edt_so_luong);
        tvThanhTien = findViewById(R.id.tv_thanh_tien);
        btnLuuDonHang = findViewById(R.id.btn_luu_don_hang);

        dbHelper = new DBHelper(this);

        loadSpinnersData();
        setupListeners();
    }

    private void loadSpinnersData() {
        sachList = dbHelper.getAllSach();
        khachHangList = dbHelper.getAllKhachHang();

        ArrayAdapter<Sach> sachAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, sachList);
        sachAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSach.setAdapter(sachAdapter);

        ArrayAdapter<KhachHang> khachHangAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, khachHangList);
        khachHangAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerKhachHang.setAdapter(khachHangAdapter);
    }

    private void setupListeners() {
        // Chọn ngày
        edtNgayDat.setOnClickListener(v -> showDatePickerDialog());

        // Spinner Sách
        spinnerSach.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedSach = (Sach) parent.getItemAtPosition(position);
                tinhThanhTien();
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Spinner Khách hàng
        spinnerKhachHang.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedKhachHang = (KhachHang) parent.getItemAtPosition(position);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // EditText Số lượng
        edtSoLuong.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                tinhThanhTien();
            }
            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Nút Lưu
        btnLuuDonHang.setOnClickListener(v -> saveDonHang());
    }

    private void showDatePickerDialog() {
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, year1, monthOfYear, dayOfMonth) -> {
                    Calendar newDate = Calendar.getInstance();
                    newDate.set(year1, monthOfYear, dayOfMonth);
                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                    edtNgayDat.setText(sdf.format(newDate.getTime()));
                }, year, month, day);
        datePickerDialog.show();
    }

    private void tinhThanhTien() {
        if (selectedSach == null) return;

        String soLuongStr = edtSoLuong.getText().toString();
        if (soLuongStr.isEmpty()) {
            tvThanhTien.setText("Thành tiền: 0 VND");
            return;
        }

        try {
            int soLuong = Integer.parseInt(soLuongStr);
            double gia = selectedSach.getGia();
            double thanhTien = soLuong * gia;
            tvThanhTien.setText(String.format(Locale.US, "Thành tiền: %,.0f VND", thanhTien));
        } catch (NumberFormatException e) {
            tvThanhTien.setText("Thành tiền: 0 VND");
        }
    }

    private void saveDonHang() {
        String ngayDat = edtNgayDat.getText().toString().trim();
        String soLuongStr = edtSoLuong.getText().toString().trim();

        if (selectedSach == null || selectedKhachHang == null || ngayDat.isEmpty() || soLuongStr.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            return;
        }

        int soLuong = Integer.parseInt(soLuongStr);
        double thanhTien = soLuong * selectedSach.getGia();

        DonHang donHang = new DonHang(0, selectedSach.getId(), selectedKhachHang.getId(), ngayDat, soLuong, thanhTien);

        long id = dbHelper.insertDonHang(donHang);
        if (id > 0) {
            Toast.makeText(this, "Tạo đơn hàng thành công!", Toast.LENGTH_SHORT).show();
            finish(); // Đóng Activity sau khi lưu
        } else {
            Toast.makeText(this, "Tạo đơn hàng thất bại!", Toast.LENGTH_SHORT).show();
        }
    }
}
