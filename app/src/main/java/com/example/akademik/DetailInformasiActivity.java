package com.example.akademik;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.akademik.api.ApiClient;
import com.example.akademik.api.ApiInterface;
import com.example.akademik.model.Informasi;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class DetailInformasiActivity extends AppCompatActivity {

    private TextView tvJudul, tvIsi;
    private ProgressBar progressBar;
    private ApiInterface apiInterface;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_informasi);

        tvJudul = findViewById(R.id.tv_detail_judul);
        tvIsi = findViewById(R.id.tv_detail_isi);
        progressBar = findViewById(R.id.progress_bar_detail);

        // Ambil ID yang dikirim dari Adapter
        int idInfo = getIntent().getIntExtra("ID_INFO", 0);

        apiInterface = ApiClient.getClient().create(ApiInterface.class);

        if (idInfo != 0) {
            getDetailData(idInfo);
        }
    }

    private void getDetailData(int id) {
        progressBar.setVisibility(View.VISIBLE);

        Call<Informasi> call = apiInterface.getDetail(id);
        call.enqueue(new Callback<Informasi>() {
            @Override
            public void onResponse(Call<Informasi> call, Response<Informasi> response) {
                progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    Informasi info = response.body();
                    tvJudul.setText(info.getJudul());
                    tvIsi.setText(info.getIsi());
                }
            }

            @Override
            public void onFailure(Call<Informasi> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(DetailInformasiActivity.this, "Gagal memuat detail", Toast.LENGTH_SHORT).show();
            }
        });
    }
}