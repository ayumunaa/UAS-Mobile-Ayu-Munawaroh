package com.example.akademik.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.akademik.R;
import com.example.akademik.model.Jadwal;
import java.util.List;

public class JadwalAdapter extends RecyclerView.Adapter<JadwalAdapter.JadwalViewHolder> {

    private List<Jadwal> jadwalList;

    public JadwalAdapter(List<Jadwal> jadwalList) {
        this.jadwalList = jadwalList;
    }

    @NonNull
    @Override
    public JadwalViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_jadwal, parent, false);
        return new JadwalViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JadwalViewHolder holder, int position) {
        Jadwal jadwal = jadwalList.get(position);

        holder.tvHari.setText(jadwal.getHari().toUpperCase());

        // Gabungkan jam dan matkul sesuai desain (misal: "08.00 - Pemrograman Web 1")
        String matkulText = jadwal.getJam() + " - " + jadwal.getMatkul();
        holder.tvMatkul.setText(matkulText);

        // Gabungkan ruangan dan dosen
        String ruanganText = jadwal.getRuangan() + " | Dosen: " + jadwal.getDosen();
        holder.tvRuangan.setText(ruanganText);
    }

    @Override
    public int getItemCount() {
        return jadwalList.size();
    }

    public static class JadwalViewHolder extends RecyclerView.ViewHolder {
        TextView tvHari, tvMatkul, tvRuangan;

        public JadwalViewHolder(@NonNull View itemView) {
            super(itemView);
            tvHari = itemView.findViewById(R.id.tv_hari);
            tvMatkul = itemView.findViewById(R.id.tv_matkul);
            tvRuangan = itemView.findViewById(R.id.tv_ruangan);
        }
    }
}