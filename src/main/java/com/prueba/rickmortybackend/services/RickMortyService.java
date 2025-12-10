package com.prueba.rickmortybackend.services;

import com.prueba.rickmortybackend.models.ApiResponse;
import com.prueba.rickmortybackend.models.Character;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class RickMortyService {
    private final String API_URL = "https://rickandmortyapi.com/api/character/";

    public List<Character> getCharacters(String name) {
        RestTemplate restTemplate = new RestTemplate();
        String url = API_URL;

        if (name != null && !name.isEmpty()) {
            url += "?name=" + name;
        }

        try {
            ApiResponse apiResponse = restTemplate.getForObject(url, ApiResponse.class);
            if (apiResponse != null) {
                return apiResponse.getResults();
            }
        } catch (Exception e) {
            return List.of();
        }

        return List.of();
    }
}