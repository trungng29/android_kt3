package com.example.appkt3.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appkt3.R; // Cần import R để lấy ID
import com.example.appkt3.adapter.SachAdapter;
import com.example.appkt3.database.DBHelper;
// import com.example.appkt3.databinding.FragmentDsSachBinding; // Bỏ import này
import com.example.appkt3.model.Sach;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

// 1. Đổi tên class cho khớp với tên file
public class DanhSachFragment extends Fragment {

    // 2. Khai báo các View
    private SearchView searchView;
    private CheckBox checkboxKhoaHoc, checkboxVanHoc, checkboxThieuNhi;
    private RecyclerView recyclerViewSach;

    private DBHelper dbHelper;
    private SachAdapter sachAdapter;
    private List<Sach> originalSachList;
    private String currentSearchQuery = "";
    private Set<String> selectedCategories = new HashSet<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // 3. Inflate layout một cách thông thường
        View view = inflater.inflate(R.layout.fragment_danh_sach, container, false);
        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // 4. Ánh xạ các View bằng findViewById
        searchView = view.findViewById(R.id.searchView);
        checkboxKhoaHoc = view.findViewById(R.id.checkbox_khoa_hoc);
        checkboxVanHoc = view.findViewById(R.id.checkbox_van_hoc);
        checkboxThieuNhi = view.findViewById(R.id.checkbox_thieu_nhi);
        recyclerViewSach = view.findViewById(R.id.recyclerView_sach);

        dbHelper = new DBHelper(getContext());
        originalSachList = dbHelper.getAllSach();

        sachAdapter = new SachAdapter(new ArrayList<>());
        recyclerViewSach.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewSach.setAdapter(sachAdapter);

        setupSearchView();
        setupCategoryCheckboxes();
        filterList(); // Hiển thị danh sách ban đầu
    }

    private void setupSearchView() {
        // 5. Thay thế binding.searchView bằng searchView
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                currentSearchQuery = newText;
                filterList();
                return true;
            }
        });
    }

    private void setupCategoryCheckboxes() {
        CompoundButton.OnCheckedChangeListener listener = (buttonView, isChecked) -> {
            String category = buttonView.getText().toString();
            if (isChecked) {
                selectedCategories.add(category);
            } else {
                selectedCategories.remove(category);
            }
            filterList();
        };
        // 6. Thay thế binding.checkbox... bằng checkbox...
        checkboxKhoaHoc.setOnCheckedChangeListener(listener);
        checkboxVanHoc.setOnCheckedChangeListener(listener);
        checkboxThieuNhi.setOnCheckedChangeListener(listener);
    }

    private void filterList() {
        List<Sach> filteredList = new ArrayList<>(originalSachList);

        // Lọc theo text search
        if (!currentSearchQuery.isEmpty()) {
            filteredList = filteredList.stream()
                    .filter(sach -> sach.getTenSach().toLowerCase().contains(currentSearchQuery.toLowerCase()))
                    .collect(Collectors.toList());
        }

        // Lọc theo thể loại
        if (!selectedCategories.isEmpty()) {
            filteredList = filteredList.stream()
                    .filter(sach -> selectedCategories.contains(sach.getTheLoai()))
                    .collect(Collectors.toList());
        }

        sachAdapter.updateList(filteredList);
    }

    @Override
    public void onResume() {
        super.onResume();
        // Cập nhật lại danh sách khi quay lại Fragment (ví dụ sau khi thêm sách mới)
        originalSachList = dbHelper.getAllSach();
        filterList();
    }
}
