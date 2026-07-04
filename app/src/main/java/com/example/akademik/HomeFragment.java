package com.example.akademik;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.card.MaterialCardView;

public class HomeFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        // Inisialisasi ID sesuai XML
        MaterialCardView cardProfil = view.findViewById(R.id.card_profil);
        MaterialCardView menuKrs = view.findViewById(R.id.menu_krs);
        MaterialCardView menuKhs = view.findViewById(R.id.menu_khs);
        MaterialCardView menuAbsensi = view.findViewById(R.id.menu_absensi);
        MaterialCardView menuPembayaran = view.findViewById(R.id.menu_bayar);
        MaterialCardView menuInformasi = view.findViewById(R.id.menu_info);
        MaterialCardView menuJadwal = view.findViewById(R.id.menu_jadwal);

        // Setup OnClickListener
        if (cardProfil != null) cardProfil.setOnClickListener(v -> navigateTo(new ProfileFragment()));
        if (menuKrs != null) menuKrs.setOnClickListener(v -> navigateTo(new KrsFragment()));
        if (menuKhs != null) menuKhs.setOnClickListener(v -> navigateTo(new KhsFragment()));
        if (menuAbsensi != null) menuAbsensi.setOnClickListener(v -> navigateTo(new AbsensiFragment()));
        if (menuJadwal != null) menuJadwal.setOnClickListener(v -> navigateTo(new JadwalFragment()));
        if (menuPembayaran != null) menuPembayaran.setOnClickListener(v -> navigateTo(new BayarFragment()));

        // PERBAIKAN: Klik Informasi sekarang membuka InfoFragment
        if (menuInformasi != null) {
            menuInformasi.setOnClickListener(v -> navigateTo(new InfoFragment()));
        }

        return view;
    }

    private void navigateTo(Fragment fragment) {
        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).replaceFragment(fragment);
        }
    }
}