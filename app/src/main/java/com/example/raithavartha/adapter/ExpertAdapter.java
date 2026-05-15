package com.example.raithavartha.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.raithavartha.R;
import com.example.raithavartha.model.ExpertItem;

import java.util.List;

public class ExpertAdapter extends
        RecyclerView.Adapter<ExpertAdapter.ViewHolder> {

    List<ExpertItem> expertList;

    public ExpertAdapter(
            List<ExpertItem> expertList
    ) {

        this.expertList = expertList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType
    ) {

        View view = LayoutInflater.from(
                parent.getContext()
        ).inflate(
                R.layout.item_expert,
                parent,
                false
        );

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull ViewHolder holder,
            int position
    ) {

        ExpertItem item =
                expertList.get(position);

        holder.textCrop.setText(
                item.crop
        );

        holder.textRegion.setText(
                item.region
        );

        holder.textQuestion.setText(
                item.question
        );

        holder.textAnswer.setText(
                item.answer
        );
    }

    @Override
    public int getItemCount() {

        return expertList.size();
    }

    public static class ViewHolder
            extends RecyclerView.ViewHolder {

        TextView textCrop;

        TextView textRegion;

        TextView textQuestion;

        TextView textAnswer;

        public ViewHolder(
                @NonNull View itemView
        ) {

            super(itemView);

            textCrop =
                    itemView.findViewById(
                            R.id.textCrop
                    );

            textRegion =
                    itemView.findViewById(
                            R.id.textRegion
                    );

            textQuestion =
                    itemView.findViewById(
                            R.id.textQuestion
                    );

            textAnswer =
                    itemView.findViewById(
                            R.id.textAnswer
                    );
        }
    }
}
