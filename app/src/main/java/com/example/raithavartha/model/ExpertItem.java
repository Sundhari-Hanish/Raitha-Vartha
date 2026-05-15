package com.example.raithavartha.model;

public class ExpertItem {

    public String question;

    public String answer;

    public String crop;

    public String region;

    public ExpertItem(
            String question,
            String answer,
            String crop,
            String region
    ) {

        this.question = question;

        this.answer = answer;

        this.crop = crop;

        this.region = region;
    }
}
