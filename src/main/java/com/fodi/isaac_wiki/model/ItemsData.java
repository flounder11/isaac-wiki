package com.fodi.isaac_wiki.model;

import lombok.Data;

import java.util.List;

@Data
public class ItemsData {
    private List<Item> passive;
    private List<Item> activated;
}
