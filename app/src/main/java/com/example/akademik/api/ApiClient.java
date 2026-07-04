package com.example.akademik.api;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    // Emulator Android Studio
    private static final String BASE_URL = "http://10.0.2.2/api_akademik/";

    // Jika memakai HP asli gunakan IP Laptop
    // private static final String BASE_URL = "http://192.168.1.10/api_akademik/";

    private static Retrofit retrofit;

    public static Retrofit getClient(){

        if(retrofit == null){

            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();

        }

        return retrofit;

    }

}