package com.example.akademik.model;

import com.google.gson.annotations.SerializedName;

public class LoginResponse {
    @SerializedName("success")
    private boolean success;

    @SerializedName("nama")
    private String nama;

    @SerializedName("npm")
    private String npm;

    public boolean isSuccess() {
        return success;
    }

    // TAMBAHKAN KODE INI:
    public String getNama() {
        return nama;
    }

    // TAMBAHKAN KODE INI:
    public String getNpm() {
        return npm;
    }
}