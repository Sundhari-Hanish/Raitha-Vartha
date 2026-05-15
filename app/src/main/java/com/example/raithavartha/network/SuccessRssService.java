package com.example.raithavartha.network;

import com.example.raithavartha.model.RssFeed;

import retrofit2.Call;
import retrofit2.http.GET;

public interface SuccessRssService {

    @GET("rss/search?q=farmer+success+story")
    Call<RssFeed> getFeed();
}
