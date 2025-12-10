package com.prueba.rickmortybackend.models;

import lombok.Data;
import java.util.Map;

@Data
public class Character {
    private int id;
    private String name;
    private String status;
    private String species;
    private String image;
    private Map<String, String> location;
    private Map<String, String> origin;
}