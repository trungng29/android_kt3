package com.example.appkt3.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner; // Import Spinner
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView; // Import RecyclerView

import com.example.appkt3.R; // Import R
import com.example.appkt3.adapter.DonHangAdapter;
import com.example.appkt3.database.DBHelper;
// import com.example.appkt3.databinding.FragmentDsDonHangBinding; // Bỏ import này
import com.example.appkt3.model.DonHang;
import com.example.appkt3.model.KhachHang;

import java.util.ArrayList;
import java.util.List;

public class DSDonHangFragment extends Fragment {

    // 1. Khai báo các View
    private Spinner spinnerDsKhachHang;
    private RecyclerView recyclerViewDonHang;

    private DBHelper dbHelper;
    private DonHangAdapter donHangAdapter;
    private List<KhachHang> khachHangList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // 2. Inflate layout một cách thông thường
        View view = inflater.inflate(R.layout.fragment_danh_sach_don_hang, container, false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 3. Ánh xạ View bằng findViewById
        spinnerDsKhachHang = view.findViewById(R.id.spinner_ds_khach_hang);
        recyclerViewDonHang = view.findViewById(R.id.recyclerView_don_hang);

        dbHelper = new DBHelper(getContext());

        setupRecyclerView();
        loadKhachHangSpinner();
        setupSpinnerListener();
    }

    private void setupRecyclerView() {
        donHangAdapter = new DonHangAdapter(new ArrayList<>());
        // 4. Thay thế binding.recyclerViewDonHang
        recyclerViewDonHang.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewDonHang.setAdapter(donHangAdapter);
    }

    private void loadKhachHangSpinner() {
        khachHangList = dbHelper.getAllKhachHang();
        ArrayAdapter<KhachHang> adapter = new ArrayAdapter<>(getContext(), android.R.layout.simple_spinner_item, khachHangList);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        // 5. Thay thế binding.spinnerDsKhachHang
        spinnerDsKhachHang.setAdapter(adapter);
    }

    private void setupSpinnerListener() {
        // 6. Thay thế binding.spinnerDsKhachHang
        spinnerDsKhachHang.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                KhachHang selectedKhachHang = (KhachHang) parent.getItemAtPosition(position);
                if (selectedKhachHang != null) {
                    loadDonHangList(selectedKhachHang.getId());
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                donHangAdapter.updateList(new ArrayList<>());
            }
        });
    }

    private void loadDonHangList(int khachHangId) {
        List<DonHang> donHangList = dbHelper.getDonHangByKhachHangId(khachHangId);
        donHangAdapter.updateList(donHangList);
    }

    @Override
    public void onResume() {
        super.onResume();
        // Tải lại dữ liệu khi quay lại fragment
        loadKhachHangSpinner();

        // Tự động chọn và tải lại danh sách cho item đang được chọn (nếu có)
        // 7. Thay thế binding.spinnerDsKhachHang
        if (spinnerDsKhachHang.getAdapter() != null && spinnerDsKhachHang.getAdapter().getCount() > 0) {
            KhachHang selected = (KhachHang) spinnerDsKhachHang.getSelectedItem();
            if (selected != null) {
                loadDonHangList(selected.getId());
            }
        }
    }
}
