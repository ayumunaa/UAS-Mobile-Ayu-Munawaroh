package com.example.akademik.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.example.akademik.DetailInformasiActivity;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.akademik.R;
import com.example.akademik.model.Informasi;

import java.util.List;

public class InformasiAdapter extends RecyclerView.Adapter<InformasiAdapter.InfoViewHolder> {

    private Context context;
    private List<Informasi> infoList;

    public InformasiAdapter(Context context, List<Informasi> infoList) {
        this.context = context;
        this.infoList = infoList;
    }

    @NonNull
    @Override
    public InfoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_informasi, parent, false);
        return new InfoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull InfoViewHolder holder, int position) {
        Informasi info = infoList.get(position);

        holder.tvJudul.setText(info.getJudul());
        holder.tvTanggal.setText(info.getTanggal());

        // Aksi ketika item di-klik (Memenuhi syarat: Detail Data)
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, DetailInformasiActivity.class);
                intent.putExtra("ID_INFO", info.getId()); // Kirim ID ke halaman detail
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return infoList.size();
    }

    public static class InfoViewHolder extends RecyclerView.ViewHolder {
        TextView tvJudul, tvTanggal;

        public InfoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvJudul = itemView.findViewById(R.id.tv_judul_info);
            tvTanggal = itemView.findViewById(R.id.tv_tanggal_info);
        }
    }
}