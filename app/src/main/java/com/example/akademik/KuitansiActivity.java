package com.example.akademik;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class KuitansiActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Pastikan R.layout.activity_kuitansi adalah file XML kuitansi yang Anda kirim tadi
        setContentView(R.layout.layout_kuitansi);

        TextView txtTotal = findViewById(R.id.txt_total_kuitansi);
        MaterialButton btnKembali = findViewById(R.id.btn_kembali);

        // Ambil data dari fragment sebelumnya
        String nominal = getIntent().getStringExtra("NOMINAL_BAYAR");
        if (nominal != null) {
            txtTotal.setText("Rp " + nominal);
        }

        if (btnKembali != null) {
            btnKembali.setOnClickListener(v -> finish()); // Tutup kuitansi, kembali ke Home
        }
    }
}