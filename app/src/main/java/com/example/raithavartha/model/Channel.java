package com.example.raithavartha.model;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;

import java.util.List;

@Root(name = "channel", strict = false)
public class Channel {

    @Element(name = "title", required = false)
    public String title;

    @Element(name = "description", required = false)
    public String description;

    @Element(name = "link", required = false)
    public String link;

    @ElementList(
            entry = "item",
            inline = true,
            required = false
    )
    public List<RssItem> items;
}

