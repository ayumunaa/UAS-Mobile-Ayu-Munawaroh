package com.example.akademik;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.example.akademik.api.ApiClient;
import com.example.akademik.api.ApiInterface;
import com.example.akademik.model.Mahasiswa;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class ProfileFragment extends Fragment {

    private TextView tvNama, tvNpm;
    private ImageView imgProfile;
    private ProgressBar progressBar;
    private ApiInterface apiInterface;
    private String npmUser = "230201033"; // Ganti sesuai session login

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        // Inisialisasi ID sesuai XML
        tvNama = view.findViewById(R.id.txt_profile_name);
        tvNpm = view.findViewById(R.id.tv_npm);
        imgProfile = view.findViewById(R.id.img_profile);
        progressBar = view.findViewById(R.id.progress_bar_profil);
        Button btnLogout = view.findViewById(R.id.btn_logout);

        apiInterface = ApiClient.getClient().create(ApiInterface.class);

        getProfilData();

        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(getActivity(), LoginActivity.class);
            startActivity(intent);
            if (getActivity() != null) getActivity().finish();
        });

        return view;
    }

    private void getProfilData() {
        if (progressBar != null) progressBar.setVisibility(View.VISIBLE);

        Call<Mahasiswa> call = apiInterface.getProfil(npmUser);
        call.enqueue(new Callback<Mahasiswa>() {
            @Override
            public void onResponse(Call<Mahasiswa> call, Response<Mahasiswa> response) {
                if (progressBar != null) progressBar.setVisibility(View.GONE);

                if (response.isSuccessful() && response.body() != null) {
                    Mahasiswa mhs = response.body();
                    if (tvNama != null) tvNama.setText(mhs.getNama());
                    if (tvNpm != null) tvNpm.setText(mhs.getNpm());
                }
            }

            @Override
            public void onFailure(Call<Mahasiswa> call, Throwable t) {
                if (progressBar != null) progressBar.setVisibility(View.GONE);
                Toast.makeText(getActivity(), "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}