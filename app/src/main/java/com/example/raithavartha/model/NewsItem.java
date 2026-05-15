
package com.example.raithavartha.model;

public class NewsItem {

    public String title;

    public String description;

    public String link;

    public String crop;

    public NewsItem(
            String title,
            String description,
            String link,
            String crop
    ) {

        this.title = title;
        this.description = description;
        this.link = link;
        this.crop = crop;
    }
}

