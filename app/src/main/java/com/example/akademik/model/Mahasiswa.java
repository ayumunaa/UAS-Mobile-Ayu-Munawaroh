package com.example.akademik.model;

import com.google.gson.annotations.SerializedName;

public class Mahasiswa {

    @SerializedName("id")
    private String id;

    @SerializedName("npm")
    private String npm;

    @SerializedName("nama")
    private String nama;

    @SerializedName("password")
    private String password;
    @SerializedName("prodi")
    private String prodi;

    @SerializedName("semester")
    private String semester;

    @SerializedName("foto")
    private String foto;

    public String getId() {
        return id;
    }

    public String getNpm() {
        return npm;
    }

    public String getNama() {
        return nama;
    }

    public String getProdi() {
        return prodi;
    }

    public String getSemester() {
        return semester;
    }

    public String getFoto() {
        return foto;
    }
}