package com.fodi.isaac_wiki.model;

import lombok.Data;

@Data
public class Item {
    private String id;
    private String name;
    private String quote;
    private String icon;
    private String description;
    private String quality;
    private String type;
}
