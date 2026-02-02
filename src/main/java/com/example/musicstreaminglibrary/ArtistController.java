package com.example.musicstreaminglibrary;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ArtistController {
    @GetMapping("/artists")
    public String getArtists() {
        return "List of artists";
    }
}
