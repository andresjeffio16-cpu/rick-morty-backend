package com.prueba.rickmortybackend.models;

import lombok.Data;
import java.util.List;

@Data
public class ApiResponse {
    private List<Character> results;
}

