package com.example.raithavartha.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.raithavartha.R;
import com.example.raithavartha.adapter.NewsAdapter;
import com.example.raithavartha.model.NewsItem;
import com.example.raithavartha.model.RssFeed;
import com.example.raithavartha.model.RssItem;
import com.example.raithavartha.network.RetrofitClient;
import com.example.raithavartha.network.SuccessRssService;
import com.example.raithavartha.utils.CropDetector;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SuccessFragment extends Fragment {

    RecyclerView recyclerSuccess;

    List<NewsItem> storyList =
            new ArrayList<>();

    NewsAdapter adapter;

    public SuccessFragment() {

    }

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState
    ) {

        View view = inflater.inflate(
                R.layout.fragment_success,
                container,
                false
        );

        recyclerSuccess =
                view.findViewById(
                        R.id.recyclerSuccess
                );

        recyclerSuccess.setLayoutManager(
                new LinearLayoutManager(
                        getContext()
                )
        );

        adapter = new NewsAdapter(
                getContext(),
                storyList
        );

        recyclerSuccess.setAdapter(adapter);

        loadStories();

        return view;
    }

    private void loadStories() {

        SuccessRssService api =
                RetrofitClient
                        .getRetrofit()
                        .create(
                                SuccessRssService.class
                        );

        api.getFeed().enqueue(
                new Callback<RssFeed>() {

                    @Override
                    public void onResponse(
                            Call<RssFeed> call,
                            Response<RssFeed> response
                    ) {

                        if(
                                response.body() != null
                                        &&
                                        response.body().channel != null
                                        &&
                                        response.body().channel.items != null
                        ) {

                            storyList.clear();

                            for(
                                    RssItem item :
                                    response.body().channel.items
                            ) {

                                String title =
                                        item.title != null
                                                ?
                                                item.title
                                                :
                                                "No title";

                                String desc =
                                        item.description != null
                                                ?
                                                android.text.Html
                                                        .fromHtml(
                                                                item.description
                                                        )
                                                        .toString()
                                                :
                                                "No description";

                                String link =
                                        item.link != null
                                                ?
                                                item.link
                                                :
                                                "https://google.com";

                                String crop =
                                        CropDetector.detect(
                                                title + desc
                                        );

                                NewsItem story =
                                        new NewsItem(
                                                title,
                                                desc,
                                                link,
                                                crop
                                        );

                                storyList.add(story);
                            }

                            adapter.notifyDataSetChanged();
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<RssFeed> call,
                            Throwable t
                    ) {

                        t.printStackTrace();
                    }
                });
    }
}
