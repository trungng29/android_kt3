package com.example.appkt3.databasehelper;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import com.example.appkt3.model.Song;

import java.util.ArrayList;
import java.util.List;

public class SongDBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "music.db";
    private static final int DATABASE_VERSION = 1;

    // Bảng bài hát
    private static final String TABLE_SONG = "Song";
    private static final String COLUMN_SONG_ID = "id";
    private static final String COLUMN_SONG_TITLE = "title";
    private static final String COLUMN_SONG_SINGER_ID = "singer_id";
    private static final String COLUMN_SONG_ALBUM_ID = "album_id";
    private static final String COLUMN_SONG_GENRE = "genre";
    private static final String COLUMN_SONG_FAVORITE = "favorite";

    // Bảng ca sĩ
    private static final String TABLE_SINGER = "Singer";
    private static final String COLUMN_SINGER_ID = "id";
    private static final String COLUMN_SINGER_NAME = "name";
    private static final String COLUMN_SINGER_IMAGE = "image";
    private static final String COLUMN_SINGER_INFO = "info";

    // Bảng album
    private static final String TABLE_ALBUM = "Album";
    private static final String COLUMN_ALBUM_ID = "id";
    private static final String COLUMN_ALBUM_TITLE = "title";
    private static final String COLUMN_ALBUM_DATE = "release_date";
    private static final String COLUMN_ALBUM_SONGCOUNT = "song_count";

    public SongDBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tạo bảng Singer
        String createSingerTable = "CREATE TABLE " + TABLE_SINGER + " (" +
                COLUMN_SINGER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_SINGER_NAME + " TEXT, " +
                COLUMN_SINGER_IMAGE + " TEXT, " +
                COLUMN_SINGER_INFO + " TEXT)";
        db.execSQL(createSingerTable);

        // Tạo bảng Album
        String createAlbumTable = "CREATE TABLE " + TABLE_ALBUM + " (" +
                COLUMN_ALBUM_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_ALBUM_TITLE + " TEXT, " +
                COLUMN_ALBUM_DATE + " TEXT, " +
                COLUMN_ALBUM_SONGCOUNT + " INTEGER)";
        db.execSQL(createAlbumTable);

        // Tạo bảng Song
        String createSongTable = "CREATE TABLE " + TABLE_SONG + " (" +
                COLUMN_SONG_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_SONG_TITLE + " TEXT, " +
                COLUMN_SONG_SINGER_ID + " INTEGER, " +
                COLUMN_SONG_ALBUM_ID + " INTEGER, " +
                COLUMN_SONG_GENRE + " TEXT, " +
                COLUMN_SONG_FAVORITE + " INTEGER, " +
                "FOREIGN KEY(" + COLUMN_SONG_SINGER_ID + ") REFERENCES " + TABLE_SINGER + "(" + COLUMN_SINGER_ID + "), " +
                "FOREIGN KEY(" + COLUMN_SONG_ALBUM_ID + ") REFERENCES " + TABLE_ALBUM + "(" + COLUMN_ALBUM_ID + "))";
        db.execSQL(createSongTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SONG);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SINGER);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ALBUM);
        onCreate(db);
    }

    // 🟩 Thêm bài hát mới
    public long insertSong(Song song) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_SONG_TITLE, song.getTitle());
        values.put(COLUMN_SONG_SINGER_ID, song.getSinger() != null ? song.getSinger().getId() : null);
        values.put(COLUMN_SONG_ALBUM_ID, song.getAlbum() != null ? song.getAlbum().getId() : null);
        values.put(COLUMN_SONG_GENRE, song.getGenre());
        values.put(COLUMN_SONG_FAVORITE, song.isFavorite() ? 1 : 0);
        long result = db.insert(TABLE_SONG, null, values);
        db.close();
        return result;
    }

    // 🟨 Lấy tất cả bài hát
    public List<Song> getAllSongs() {
        List<Song> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_SONG, null);
        if (cursor.moveToFirst()) {
            do {
                Song song = new Song();
                song.setId(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SONG_ID)));
                song.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SONG_TITLE)));
                song.setGenre(cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_SONG_GENRE)));
                song.setFavorite(cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_SONG_FAVORITE)) == 1);
                list.add(song);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return list;
    }

    // 🟦 Xóa bài hát
    public void deleteSong(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_SONG, COLUMN_SONG_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
    }

    // 🟧 Cập nhật bài hát
    public int updateSong(Song song) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_SONG_TITLE, song.getTitle());
        values.put(COLUMN_SONG_GENRE, song.getGenre());
        values.put(COLUMN_SONG_FAVORITE, song.isFavorite() ? 1 : 0);
        int result = db.update(TABLE_SONG, values, COLUMN_SONG_ID + "=?", new String[]{String.valueOf(song.getId())});
        db.close();
        return result;
    }

}
