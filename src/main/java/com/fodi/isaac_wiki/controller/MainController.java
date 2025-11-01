package com.fodi.isaac_wiki.controller;

import com.fodi.isaac_wiki.service.IsaacService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MainController {
    private IsaacService isaacService;

    public MainController(IsaacService isaacService) {
        this.isaacService = isaacService;
    }

    @GetMapping("item/{name}")
    public ResponseEntity<?> itemByName(@PathVariable String name) {
        isaacService.loadData();
        String response = String.valueOf(isaacService.findItemByName(name));
        return ResponseEntity.ok(response);
    }
}
