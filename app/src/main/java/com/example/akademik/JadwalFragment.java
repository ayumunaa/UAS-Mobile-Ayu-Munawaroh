package com.example.akademik;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.akademik.adapter.JadwalAdapter;
import com.example.akademik.api.ApiClient;
import com.example.akademik.api.ApiInterface;
import com.example.akademik.model.Jadwal;
import com.google.android.material.snackbar.Snackbar; // Import Snackbar

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class JadwalFragment extends Fragment {

    private RecyclerView rvJadwal;
    private ProgressBar progressBar;
    private JadwalAdapter adapter;
    private ApiInterface apiInterface;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_jadwal, container, false);

        // 1. Inisialisasi View
        rvJadwal = view.findViewById(R.id.rv_jadwal);
        progressBar = view.findViewById(R.id.progress_bar_jadwal);

        // 2. Setup RecyclerView
        rvJadwal.setLayoutManager(new LinearLayoutManager(getContext()));

        // 3. Inisialisasi API
        apiInterface = ApiClient.getClient().create(ApiInterface.class);

        // 4. Panggil data
        getJadwalData();

        return view;
    }

    private void getJadwalData() {
        // Tampilkan loading sebelum request
        if (progressBar != null) progressBar.setVisibility(View.VISIBLE);

        Call<List<Jadwal>> call = apiInterface.getJadwal();
        call.enqueue(new Callback<List<Jadwal>>() {
            @Override
            public void onResponse(Call<List<Jadwal>> call, Response<List<Jadwal>> response) {
                if (progressBar != null) progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {
                    List<Jadwal> jadwalList = response.body();
                    adapter = new JadwalAdapter(jadwalList);
                    rvJadwal.setAdapter(adapter);
                } else {
                    showRetrySnackbar("Gagal memuat jadwal");
                }
            }

            @Override
            public void onFailure(Call<List<Jadwal>> call, Throwable t) {
                if (progressBar != null) progressBar.setVisibility(View.GONE);
                showRetrySnackbar("Koneksi bermasalah: " + t.getMessage());
            }
        });
    }

    // Fungsi helper untuk menampilkan Snackbar dengan opsi Retry
    private void showRetrySnackbar(String message) {
        if (getView() != null) {
            Snackbar snackbar = Snackbar.make(getView(), message, Snackbar.LENGTH_INDEFINITE);
            snackbar.setAction("Retry", new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    getJadwalData(); // Memanggil ulang fungsi data
                }
            });
            snackbar.show();
        }
    }
}