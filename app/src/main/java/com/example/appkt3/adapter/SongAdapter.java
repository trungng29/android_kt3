package com.example.appkt3.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appkt3.R;
import com.example.appkt3.model.Song;

import java.util.List;

public class SongAdapter extends RecyclerView.Adapter<SongAdapter.SongViewHolder> {

    private Context context;
    private List<Song> songList;

    // Interface cho các sự kiện click
    public interface OnItemClickListener {
        void onEditClick(Song song);
        void onDeleteClick(Song song);
    }

    public SongAdapter(Context context, List<Song> songList) {
        this.context = context;
        this.songList = songList;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public void setSongList(List<Song> songList) {
        this.songList = songList;
    }

    @NonNull
    @Override
    public SongViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.card_danh_sach, parent, false);
        return new SongViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SongViewHolder holder, int position) {
        Song song = songList.get(position);

        holder.tvTitle.setText(song.getTitle());
        holder.tvSinger.setText("Ca sĩ: " + song.getSinger());
        holder.tvAlbum.setText("Album: " + song.getAlbum());
        holder.tvGenre.setText("Thể loại: " + song.getGenre());
    }

    @Override
    public int getItemCount() {
        return songList != null ? songList.size() : 0;
    }

    public static class SongViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle, tvSinger, tvAlbum, tvGenre;
        ImageButton btnEdit, btnDelete;

        public SongViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvSinger = itemView.findViewById(R.id.tvSinger);
            tvAlbum = itemView.findViewById(R.id.tvAlbum);
            tvGenre = itemView.findViewById(R.id.tvGenre);
        }
    }

    // Cập nhật danh sách khi có thay đổi
    public void updateList(List<Song> newList) {
        this.songList = newList;
        notifyDataSetChanged();
    }
}

