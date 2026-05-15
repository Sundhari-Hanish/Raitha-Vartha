package com.example.raithavartha.network;

import com.example.raithavartha.model.RssFeed;

import retrofit2.Call;
import retrofit2.http.GET;

public interface RssService {

    @GET("rss/search?q=agriculture")
    Call<RssFeed> getFeed();
}
