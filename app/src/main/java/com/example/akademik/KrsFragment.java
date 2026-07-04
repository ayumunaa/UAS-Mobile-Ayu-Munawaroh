package com.example.akademik;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.akademik.api.ApiClient;
import com.example.akademik.api.ApiInterface;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class KrsFragment extends Fragment {
    private int totalSks = 0;
    private final int MAX_SKS = 24;
    private TextView txtAngkaSks;
    private LinearProgressIndicator progressSks;
    private ProgressBar progressBar;
    private CheckBox[] checkBoxes = new CheckBox[7];
    private final String[] idMks = {"TIF.501", "TIF.502", "UAP.005", "TIF.503", "TIF.504", "UAP.006", "TIF.505"};

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_krs, container, false);

        // Inisialisasi View
        txtAngkaSks = view.findViewById(R.id.txt_angka_sks);
        progressSks = view.findViewById(R.id.progress_sks);
        progressBar = view.findViewById(R.id.progress_bar_krs);
        MaterialButton btnSimpan = view.findViewById(R.id.btn_simpan_krs);

        // Hubungkan CheckBox
        int[] cbIds = {R.id.cb_mk1, R.id.cb_mk2, R.id.cb_mk3, R.id.cb_mk4, R.id.cb_mk5, R.id.cb_mk6, R.id.cb_mk7};
        int[] bobot = {4, 4, 2, 4, 2, 2, 4};

        for (int i = 0; i < 7; i++) {
            checkBoxes[i] = view.findViewById(cbIds[i]);
            final int b = bobot[i];
            checkBoxes[i].setOnCheckedChangeListener((v, isChecked) -> {
                totalSks += (isChecked ? b : -b);
                txtAngkaSks.setText(totalSks + " / " + MAX_SKS);
                progressSks.setProgress(totalSks);
            });
        }

        btnSimpan.setOnClickListener(v -> {
            if (totalSks == 0) Toast.makeText(getActivity(), "Pilih MK!", Toast.LENGTH_SHORT).show();
            else simpanKrs();
        });
        return view;
    }

    private void simpanKrs() {
        if(progressBar != null) progressBar.setVisibility(View.VISIBLE);
        ApiInterface api = ApiClient.getClient().create(ApiInterface.class);

        for (int i = 0; i < 7; i++) {
            if (checkBoxes[i].isChecked()) {
                api.simpanKrs("230201033", idMks[i]).enqueue(new Callback<ResponseBody>() {
                    @Override
                    public void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                        if(progressBar != null) progressBar.setVisibility(View.GONE);
                    }
                    @Override
                    public void onFailure(Call<ResponseBody> call, Throwable t) {
                        if(progressBar != null) progressBar.setVisibility(View.GONE);
                    }
                });
            }
        }
        Toast.makeText(getActivity(), "Proses tersimpan...", Toast.LENGTH_SHORT).show();
    }
}