package com.example.akademik;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class AbsensiFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_absensi, container, false);

        AutoCompleteTextView autoDosen = view.findViewById(R.id.autoCompleteDosen);
        AutoCompleteTextView autoStatus = view.findViewById(R.id.autoCompleteStatus);
        Button btnAbsen = view.findViewById(R.id.btn_submit_absensi);

        String[] dosenList = {
                "Dr. Ir. Zulkifli, S.T., M.Kom",
                "Tahta Herdian Andika, S.Kom., M.T.I",
                "Ratnasari, S.Kom., M.Kom",
                "Naufal Sinatria, S.A.B., M.M",
                "Dr. Sc. Ir. Agus Wantoro, M.Kom."
        };
        String[] statusList = {"Hadir Tepat Waktu", "Izin (Keperluan)", "Sakit (Surat Dokter)"};

        // Menggunakan simple_list_item_1 untuk tampilan list yang lebih lega
        ArrayAdapter<String> adapterDosen = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_list_item_1, dosenList);
        autoDosen.setAdapter(adapterDosen);

        ArrayAdapter<String> adapterStatus = new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_list_item_1, statusList);
        autoStatus.setAdapter(adapterStatus);

        btnAbsen.setOnClickListener(v -> {
            String dosen = autoDosen.getText().toString();
            String status = autoStatus.getText().toString();

            if (dosen.isEmpty() || status.isEmpty()) {
                Toast.makeText(getContext(), "Mohon lengkapi semua data!", Toast.LENGTH_SHORT).show();
            } else {
                // Efek sukses yang lebih menarik
                Toast.makeText(getContext(), "Presensi Berhasil Dikirim!", Toast.LENGTH_SHORT).show();
                if (getActivity() instanceof MainActivity) {
                    ((MainActivity) getActivity()).replaceFragment(new HomeFragment());
                }
            }
        });

        return view;
    }
}