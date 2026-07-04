package com.example.akademik;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.akademik.api.ApiClient;
import com.example.akademik.api.ApiInterface;
import com.example.akademik.model.LoginResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    private EditText etNpm, etPassword;
    private Button btnLogin;
    private ProgressBar progressBar;
    private ApiInterface apiInterface;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Inisialisasi View
        etNpm = findViewById(R.id.et_npm); // Sesuaikan dengan ID di XML Anda
        etPassword = findViewById(R.id.et_password);
        btnLogin = findViewById(R.id.btn_login);
        progressBar = findViewById(R.id.progress_bar);

        // Inisialisasi Retrofit
        apiInterface = ApiClient.getClient().create(ApiInterface.class);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String npm = etNpm.getText().toString();
                String password = etPassword.getText().toString();

                if (npm.isEmpty() || password.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "NPM dan Password tidak boleh kosong", Toast.LENGTH_SHORT).show();
                } else {
                    performLogin(npm, password);
                }
            }
        });
    }

    private void performLogin(String npm, String password) {
        // Tampilkan ProgressBar (Tahap 13)
        progressBar.setVisibility(View.VISIBLE);
        btnLogin.setEnabled(false);

        Call<LoginResponse> call = apiInterface.loginRequest(npm, password);
        call.enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {
                // Sembunyikan ProgressBar
                progressBar.setVisibility(View.GONE);
                btnLogin.setEnabled(true);

                if (response.isSuccessful() && response.body() != null) {
                    if (response.body().isSuccess()) {
                        String nama = response.body().getNama();
                        Toast.makeText(LoginActivity.this, "Selamat datang, " + nama, Toast.LENGTH_SHORT).show();

                        // Pindah ke MainActivity
                        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                        // Bisa bawa data NPM via intent
                        intent.putExtra("NPM", response.body().getNpm());
                        startActivity(intent);
                        finish();
                    } else {
                        Toast.makeText(LoginActivity.this, "Login gagal, NPM atau password mungkin salah", Toast.LENGTH_SHORT).show();
                    }
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                // Error Handling (Tahap 14)
                progressBar.setVisibility(View.GONE);
                btnLogin.setEnabled(true);
                Toast.makeText(LoginActivity.this, "Gagal terhubung ke server: " + t.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
}