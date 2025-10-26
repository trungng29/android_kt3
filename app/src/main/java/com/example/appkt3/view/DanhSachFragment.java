package com.example.appkt3.view;

import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast; // Thêm để test

import com.example.appkt3.R;
import com.example.appkt3.adapter.SongAdapter;
import com.example.appkt3.databasehelper.SongDBHelper; // Import SongDBHelper
import com.example.appkt3.model.Song; // Import Song model

import java.util.ArrayList;
import java.util.List;

public class DanhSachFragment extends Fragment {

    private RecyclerView recyclerViewSongs;
    private SongAdapter songAdapter;
    private SongDBHelper dbHelper;
    private List<Song> songList;

    public DanhSachFragment() {
        // Required empty public constructor
    }

    // Phương thức factory để tạo instance của Fragment (nếu bạn muốn truyền tham số)
    public static DanhSachFragment newInstance(String param1, String param2) {
        DanhSachFragment fragment = new DanhSachFragment();
        Bundle args = new Bundle();
        // args.putString(ARG_PARAM1, param1); // Nếu bạn có sử dụng các tham số này
        // args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Khởi tạo DB Helper ở đây hoặc trong onCreateView
        dbHelper = new SongDBHelper(getContext()); // getContext() hoạt động sau khi Fragment được gắn vào Activity

        // Lấy danh sách bài hát ban đầu từ DB
        songList = dbHelper.getAllSongs();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_danh_sach, container, false);

        // Ánh xạ RecyclerView từ layout của fragment
        recyclerViewSongs = view.findViewById(R.id.rvSong);

        // Cấu hình LayoutManager (ví dụ: LinearLayoutManager cho danh sách dọc)
        recyclerViewSongs.setLayoutManager(new LinearLayoutManager(getContext()));

        // Khởi tạo và gán Adapter
        songAdapter = new SongAdapter(getContext(), songList); // Sử dụng danh sách đã load ở onCreate
        recyclerViewSongs.setAdapter(songAdapter);

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        // Luôn cập nhật danh sách mỗi khi Fragment được hiển thị lại
        // (Ví dụ: sau khi quay lại từ màn hình thêm/sửa bài hát)
        loadSongsFromDatabase();
    }

    private void loadSongsFromDatabase() {
        // Lấy lại danh sách bài hát từ database
        List<Song> updatedSongList = dbHelper.getAllSongs();
        // Cập nhật dữ liệu cho adapter
        songAdapter.setSongList(updatedSongList);
    }

}