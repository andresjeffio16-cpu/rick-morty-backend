package com.prueba.rickmortybackend.controllers;

import com.prueba.rickmortybackend.models.Character;
import com.prueba.rickmortybackend.services.RickMortyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/characters")
@CrossOrigin(origins = "*")
public class CharacterController {

    @Autowired
    private RickMortyService service;

    @GetMapping
    public List<Character> getCharacters(@RequestParam(required = false) String name) {
        return service.getCharacters(name);
    }
}