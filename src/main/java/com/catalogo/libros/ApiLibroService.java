package com.catalogo.libros.service;

import com.catalogo.libros.model.Libro;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import java.util.List;

@Service
public class ApiLibroService {
    private final RestTemplate restTemplate = new RestTemplate();

    public List<Libro> buscarPorTitulo(String titulo) {
        String url = UriComponentsBuilder.fromHttpUrl("https://openlibrary.org/search.json")
                .queryParam("title", titulo)
                .toUriString();

        String response = restTemplate.getForObject(url, String.class);
        // Aquí se parsea JSON a lista de Libro usando Jackson/Gson
        return List.of(); // Placeholder
    }
}

