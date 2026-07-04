package com.example.akademik;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import androidx.fragment.app.Fragment;

public class BayarFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bayar, container, false);

        EditText etNominal = view.findViewById(R.id.et_nominal);
        Button btnBayar = view.findViewById(R.id.btn_bayar_online);

        btnBayar.setOnClickListener(v -> {
            String nominal = etNominal.getText().toString();

            // Berpindah ke KuitansiActivity (Anda bisa membuat Activity baru untuk kuitansi)
            Intent intent = new Intent(getActivity(), KuitansiActivity.class);
            intent.putExtra("NOMINAL_BAYAR", nominal);
            startActivity(intent);
        });

        return view;
    }
}