package com.example.raithavartha.model;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

@Root(name = "item", strict = false)
public class RssItem {

    @Element(name = "title", required = false)
    public String title;

    @Element(name = "description", required = false)
    public String description;

    @Element(name = "link", required = false)
    public String link;
}
