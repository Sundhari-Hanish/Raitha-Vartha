package com.example.raithavartha.adapter;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.raithavartha.R;
import com.example.raithavartha.model.NewsItem;

import java.util.List;

public class NewsAdapter extends
        RecyclerView.Adapter<NewsAdapter.NewsViewHolder> {

    Context context;

    List<NewsItem> newsList;

    public NewsAdapter(
            Context context,
            List<NewsItem> newsList
    ) {

        this.context = context;
        this.newsList = newsList;
    }

    @NonNull
    @Override
    public NewsViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {

        View view = LayoutInflater.from(context)
                .inflate(
                        R.layout.item_news,
                        parent,
                        false
                );

        return new NewsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull NewsViewHolder holder,
            int position
    ) {

        NewsItem news = newsList.get(position);

        holder.textTitle.setText(news.title);

        holder.textDescription.setText(
                news.description
        );

        holder.textCrop.setText(news.crop);

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(news.link)
            );

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {

        return newsList.size();
    }

    public static class NewsViewHolder
            extends RecyclerView.ViewHolder {

        TextView textTitle;

        TextView textDescription;

        TextView textCrop;

        public NewsViewHolder(
                @NonNull View itemView
        ) {

            super(itemView);

            textTitle =
                    itemView.findViewById(
                            R.id.textTitle
                    );

            textDescription =
                    itemView.findViewById(
                            R.id.textDescription
                    );

            textCrop =
                    itemView.findViewById(
                            R.id.textCrop
                    );
        }
    }
}

