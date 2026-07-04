package com.example.akademik;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.akademik.adapter.InformasiAdapter;
import com.example.akademik.api.ApiClient;
import com.example.akademik.api.ApiInterface;
import com.example.akademik.model.Informasi;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class InfoFragment extends Fragment {

    private RecyclerView rvInfo;
    private ProgressBar progressBar;
    private InformasiAdapter adapter;
    private ApiInterface apiInterface;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_info, container, false);

        rvInfo = view.findViewById(R.id.rv_informasi);
        progressBar = view.findViewById(R.id.progress_bar_info);
        SearchView searchView = view.findViewById(R.id.search_view);

        rvInfo.setLayoutManager(new LinearLayoutManager(getContext()));
        apiInterface = ApiClient.getClient().create(ApiInterface.class);

        // Setup SearchView
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                performSearch(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                return false;
            }
        });

        getInformasiData();

        return view;
    }

    private void getInformasiData() {
        if (progressBar != null) progressBar.setVisibility(View.VISIBLE);

        Call<List<Informasi>> call = apiInterface.getInformasi();
        call.enqueue(new Callback<List<Informasi>>() {
            @Override
            public void onResponse(Call<List<Informasi>> call, Response<List<Informasi>> response) {
                if (progressBar != null) progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    adapter = new InformasiAdapter(getActivity(), response.body());
                    rvInfo.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<Informasi>> call, Throwable t) {
                if (progressBar != null) progressBar.setVisibility(View.GONE);
                Toast.makeText(getActivity(), "Error: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void performSearch(String query) {
        if (progressBar != null) progressBar.setVisibility(View.VISIBLE);

        // Pastikan method searchInformasi sudah ada di ApiInterface Anda
        Call<List<Informasi>> call = apiInterface.searchInfo(query);
        call.enqueue(new Callback<List<Informasi>>() {
            @Override
            public void onResponse(Call<List<Informasi>> call, Response<List<Informasi>> response) {
                if (progressBar != null) progressBar.setVisibility(View.GONE);
                if (response.isSuccessful() && response.body() != null) {
                    adapter = new InformasiAdapter(getActivity(), response.body());
                    rvInfo.setAdapter(adapter);
                }
            }

            @Override
            public void onFailure(Call<List<Informasi>> call, Throwable t) {
                if (progressBar != null) progressBar.setVisibility(View.GONE);
                Toast.makeText(getActivity(), "Pencarian gagal: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}