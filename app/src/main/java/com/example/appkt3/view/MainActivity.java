package com.example.appkt3.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.appkt3.R;
import com.example.appkt3.databasehelper.SongDBHelper;
import com.example.appkt3.databinding.ActivityMainBinding;
import com.example.appkt3.model.Song;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding mainBinding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        replaceFragment(new DanhSachFragment());

        SongDBHelper db = new SongDBHelper(this);

        if (db.getAllSongs().isEmpty()) {
            db.insertSong(new Song(1, "Họa Mi Tóc Nâu", null, null, "Pop", true));
            db.insertSong(new Song(2, "Buồn của anh", null, null, "Ballad", false));
            db.insertSong(new Song(3, "Waiting For You", null, null, "Pop", true));
        }

        mainBinding.bottomNavigation.setOnItemSelectedListener(item -> {
            int id = item.getItemId();

            if (id == R.id.danhSach) {
                replaceFragment(new DanhSachFragment());
            } else if (id == R.id.thongTin) {
                replaceFragment(new ThongTinFragment());
            } else if (id == R.id.thongKe) {
                replaceFragment(new ThongKeFragment());
            }

            return true;
        });

        mainBinding.floatingActionButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, AddActivity.class);
                startActivity(intent);
            }
        });

    }

    private void replaceFragment(Fragment fragment) {
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();
        ft.replace(R.id.fragmentContainer, fragment);
        ft.commit();
    }
}

// cd %LOCALAPPDATA%\Android\sdk\platform-tools
// adb pair <PHONE_IP>:<PHONE_PORT>
// adb connect <PHONE_IP>:<PHONE_PORT_PROVIDED_ABOVE_PAIR_WITH_QR_BUTTON>