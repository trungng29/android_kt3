package com.example.appkt3.view;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.appkt3.R;
import com.example.appkt3.database.DBHelper;
import com.example.appkt3.databinding.ActivityMainBinding;
import com.example.appkt3.model.DonHang;
import com.example.appkt3.model.KhachHang;
import com.example.appkt3.model.Sach;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Khởi tạo dữ liệu mẫu
        initSampleData();

        // Mặc định hiển thị Fragment DS Sách
        replaceFragment(new DanhSachFragment());

        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_ds_sach) {
                replaceFragment(new DanhSachFragment());
            } else if (id == R.id.nav_ds_don_hang) {
                replaceFragment(new DSDonHangFragment());
            }
            return true;
        });

        binding.floatingActionButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddActivity.class);
            startActivity(intent);
        });
    }

    private void replaceFragment(Fragment fragment) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.fragment_container, fragment);
        ft.commit();
    }

    private void initSampleData() {
        DBHelper db = new DBHelper(this);

        // Chỉ thêm dữ liệu nếu bảng trống
        if (db.getAllSach().isEmpty()) {
            db.insertSach(new Sach(0, "Lập trình Android nâng cao", "Trần Văn A", 150000, "Khoa học")); // id=1
            db.insertSach(new Sach(0, "Dế Mèn Phiêu Lưu Ký", "Tô Hoài", 55000, "Văn học")); // id=2
            db.insertSach(new Sach(0, "Harry Potter và Hòn đá Phù thủy", "J.K. Rowling", 120000, "Thiếu nhi")); // id=3

            // Sách tiếng Anh mới
            db.insertSach(new Sach(0, "Clean Code", "Robert C. Martin", 250000, "Khoa học")); // id=4
            db.insertSach(new Sach(0, "The Lord of the Rings", "J.R.R. Tolkien", 350000, "Văn học")); // id=5
            db.insertSach(new Sach(0, "The Chronicles of Narnia", "C.S. Lewis", 180000, "Thiếu nhi")); // id=6
        }

        if (db.getAllKhachHang().isEmpty()) {
            db.insertKhachHang(new KhachHang(0, "Nguyễn Thị B", "0912345678", "b.nguyen@email.com")); // id=1
            db.insertKhachHang(new KhachHang(0, "Lê Văn C", "0987654321", "c.le@email.com")); // id=2

            // Người dùng mới
            db.insertKhachHang(new KhachHang(0, "John Doe", "0123456789", "john.doe@example.com")); // id=3
            db.insertKhachHang(new KhachHang(0, "Jane Smith", "0987123456", "jane.smith@example.com")); // id=4
        }

        // Thêm cứng 1 vài đơn hàng để test Fragment DS Đơn hàng
        if (db.getDonHangByKhachHangId(1).isEmpty() && db.getDonHangByKhachHangId(2).isEmpty()) {
            // Đơn hàng cũ
            db.insertDonHang(new DonHang(0, 1, 1, "25/10/2025", 2, 300000));
            db.insertDonHang(new DonHang(0, 2, 1, "25/10/2025", 1, 55000)); // Cùng ngày, sẽ xếp sau vì thành tiền nhỏ hơn
            db.insertDonHang(new DonHang(0, 3, 2, "26/10/2025", 1, 120000));

            // Đơn hàng mới cho khách hàng mới
            // John Doe (id=3) mua sách
            db.insertDonHang(new DonHang(0, 4, 3, "27/10/2025", 1, 250000)); // Mua sách "Clean Code"
            db.insertDonHang(new DonHang(0, 5, 3, "28/10/2025", 2, 700000)); // Mua 2 cuốn "The Lord of the Rings"

            // Jane Smith (id=4) mua sách
            db.insertDonHang(new DonHang(0, 6, 4, "28/10/2025", 1, 180000)); // Cùng ngày với đơn của John, khác khách hàng
        }
    }

}
