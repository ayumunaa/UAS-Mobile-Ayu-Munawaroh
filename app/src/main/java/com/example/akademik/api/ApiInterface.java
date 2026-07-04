package com.example.akademik.api;

import java.util.List;
import com.example.akademik.model.*;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;

public interface ApiInterface {

    // --- LOGIN & PROFIL ---
    @FormUrlEncoded
    @POST("login.php")
    Call<LoginResponse> loginRequest(
            @Field("npm") String npm,
            @Field("password") String password
    );

    @GET("profil.php")
    Call<Mahasiswa> getProfil(@Query("npm") String npm);

    // --- JADWAL ---
    @GET("jadwal.php")
    Call<List<Jadwal>> getJadwal();

    // --- INFORMASI ---
    @GET("informasi.php")
    Call<List<Informasi>> getInformasi();

    @GET("detail_info.php")
    Call<Informasi> getDetail(@Query("id") int id);

    @GET("search_info.php")
    Call<List<Informasi>> searchInfo(@Query("keyword") String keyword);

    // --- KHS & KRS ---
    @GET("khs.php")
    Call<List<KHS>> getKhs(@Query("npm") String npm);

    @GET("krs.php")
    Call<List<KRS>> getKrs(@Query("npm") String npm);

    // --- TAMBAHAN UNTUK SIMPAN KRS ---
    @FormUrlEncoded
    @POST("simpan_krs.php")
    Call<ResponseBody> simpanKrs(
            @Field("npm") String npm,
            @Field("id_mk") String id_mk
    );
}