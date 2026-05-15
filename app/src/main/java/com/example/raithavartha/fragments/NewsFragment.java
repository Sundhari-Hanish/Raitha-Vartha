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
import com.example.raithavartha.network.RssService;
import com.example.raithavartha.utils.CropDetector;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import androidx.appcompat.widget.SearchView;



public class NewsFragment extends Fragment {

    RecyclerView recyclerNews;

    List<NewsItem> newsList =
            new ArrayList<>();

    List<NewsItem> allNews =
            new ArrayList<>();


    NewsAdapter adapter;

    public NewsFragment() {

    }

    @Override
    public View onCreateView(
            LayoutInflater inflater,
            ViewGroup container,
            Bundle savedInstanceState
    ) {

        View view = inflater.inflate(
                R.layout.fragment_news,
                container,
                false
        );

        recyclerNews =
                view.findViewById(
                        R.id.recyclerNews
                );

        recyclerNews.setLayoutManager(
                new LinearLayoutManager(
                        getContext()
                )
        );

        adapter = new NewsAdapter(
                getContext(),
                newsList
        );

        recyclerNews.setAdapter(adapter);
        view.findViewById(R.id.btnAgriculture)
                .setOnClickListener(v -> {

                    filterNews("Agriculture");
                });

        view.findViewById(R.id.btnAll)
                .setOnClickListener(v -> {

                    filterNews("All");
                });

        view.findViewById(R.id.btnPaddy)
                .setOnClickListener(v -> {

                    filterNews("Paddy");
                });

        view.findViewById(R.id.btnCotton)
                .setOnClickListener(v -> {

                    filterNews("Cotton");
                });

        view.findViewById(R.id.btnSugarcane)
                .setOnClickListener(v -> {

                    filterNews("Sugarcane");
                });


        SearchView searchView =
                view.findViewById(
                        R.id.searchView
                );

        searchView.setOnQueryTextListener(
                new SearchView.OnQueryTextListener() {

                    @Override
                    public boolean onQueryTextSubmit(
                            String query
                    ) {

                        return false;
                    }

                    @Override
                    public boolean onQueryTextChange(
                            String newText
                    ) {

                        searchNews(newText);

                        return true;
                    }
                });
        loadNews();

        return view;
    }

    private void loadNews() {

        RssService api =
                RetrofitClient.getApi();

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

                            newsList.clear();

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

                                NewsItem news =
                                        new NewsItem(
                                                title,
                                                desc,
                                                link,
                                                crop
                                        );

                                newsList.add(news);

                                allNews.add(news);
                            }

                            adapter.notifyDataSetChanged();

                        } else {

                            newsList.clear();

                            newsList.add(
                                    new NewsItem(
                                            "RSS Loaded But Empty",
                                            "Parser returned null items",
                                            "https://google.com",
                                            "Debug"
                                    )
                            );

                            adapter.notifyDataSetChanged();
                        }
                    }

                    @Override
                    public void onFailure(
                            Call<RssFeed> call,
                            Throwable t
                    ) {

                        newsList.clear();

                        newsList.add(
                                new NewsItem(
                                        "RSS Failed",
                                        t.toString(),
                                        "https://google.com",
                                        "Error"
                                )
                        );

                        adapter.notifyDataSetChanged();
                    }
                });
    }




    private void filterNews(String crop) {

        newsList.clear();

        if(crop.equals("All")) {

            newsList.addAll(allNews);

        } else {

            for(NewsItem news : allNews) {

                if(news.crop.equals(crop)) {

                    newsList.add(news);
                }
            }
        }

        adapter.notifyDataSetChanged();




    }




    private void searchNews(String text) {

        newsList.clear();

        for(NewsItem news : allNews) {

            if(
                    news.title.toLowerCase()
                            .contains(
                                    text.toLowerCase()
                            )
            ) {

                newsList.add(news);
            }
        }

        adapter.notifyDataSetChanged();
    }


}


