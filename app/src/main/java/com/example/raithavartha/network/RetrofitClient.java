package com.example.raithavartha.network;

import retrofit2.Retrofit;
import retrofit2.converter.simplexml.SimpleXmlConverterFactory;

public class RetrofitClient {

    private static Retrofit retrofit;

    public static Retrofit getRetrofit() {

        if(retrofit == null) {

            retrofit = new Retrofit.Builder()
                    .baseUrl("https://news.google.com/")
                    .addConverterFactory(
                            SimpleXmlConverterFactory.create()
                    )
                    .build();
        }

        return retrofit;
    }

    public static RssService getApi() {

        return getRetrofit()
                .create(RssService.class);
    }
}
