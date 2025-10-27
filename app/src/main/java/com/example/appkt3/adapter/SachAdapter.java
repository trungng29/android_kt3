package com.example.appkt3.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appkt3.R;
import com.example.appkt3.model.Sach;

import java.util.List;
import java.util.Locale;

public class SachAdapter extends RecyclerView.Adapter<SachAdapter.SachViewHolder> {

    private List<Sach> sachList;

    public SachAdapter(List<Sach> sachList) {
        this.sachList = sachList;
    }

    @NonNull
    @Override
    public SachViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_sach, parent, false);
        return new SachViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SachViewHolder holder, int position) {
        Sach sach = sachList.get(position);
        holder.tvTenSach.setText(sach.getTenSach());
        holder.tvTacGia.setText("Tác giả: " + sach.getTacGia());
        holder.tvTheLoai.setText("Thể loại: " + sach.getTheLoai());
        holder.tvGia.setText(String.format(Locale.US, "Giá: %,.0f VND", sach.getGia()));
    }

    @Override
    public int getItemCount() {
        return sachList.size();
    }

    public void updateList(List<Sach> newList) {
        this.sachList = newList;
        notifyDataSetChanged();
    }

    static class SachViewHolder extends RecyclerView.ViewHolder {
        TextView tvTenSach, tvTacGia, tvTheLoai, tvGia;

        public SachViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTenSach = itemView.findViewById(R.id.tvTenSach_item);
            tvTacGia = itemView.findViewById(R.id.tvTacGia_item);
            tvTheLoai = itemView.findViewById(R.id.tvTheLoai_item);
            tvGia = itemView.findViewById(R.id.tvGia_item);
        }
    }
}

