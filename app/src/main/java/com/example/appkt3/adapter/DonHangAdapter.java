package com.example.appkt3.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appkt3.R;
import com.example.appkt3.model.DonHang;

import java.util.List;
import java.util.Locale;

public class DonHangAdapter extends RecyclerView.Adapter<DonHangAdapter.DonHangViewHolder> {

    private List<DonHang> donHangList;

    public DonHangAdapter(List<DonHang> donHangList) {
        this.donHangList = donHangList;
    }

    @NonNull
    @Override
    public DonHangViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_don_hang, parent, false);
        return new DonHangViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DonHangViewHolder holder, int position) {
        DonHang donHang = donHangList.get(position);
        holder.tvTenSach.setText(donHang.getTenSach());
        holder.tvSoLuong.setText("Số lượng: " + donHang.getSoLuong());
        holder.tvNgayDat.setText("Ngày đặt: " + donHang.getNgayDatHang());
        holder.tvThanhTien.setText(String.format(Locale.US, "Thành tiền: %,.0f VND", donHang.getThanhTien()));
    }

    @Override
    public int getItemCount() {
        return donHangList.size();
    }

    public void updateList(List<DonHang> newList) {
        this.donHangList = newList;
        notifyDataSetChanged();
    }

    static class DonHangViewHolder extends RecyclerView.ViewHolder {
        TextView tvTenSach, tvSoLuong, tvNgayDat, tvThanhTien;

        public DonHangViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTenSach = itemView.findViewById(R.id.tvTenSach_dh_item);
            tvSoLuong = itemView.findViewById(R.id.tvSoLuong_dh_item);
            tvNgayDat = itemView.findViewById(R.id.tvNgayDat_dh_item);
            tvThanhTien = itemView.findViewById(R.id.tvThanhTien_dh_item);
        }
    }
}
