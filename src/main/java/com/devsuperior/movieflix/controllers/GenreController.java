package com.devsuperior.movieflix.controllers;

import com.devsuperior.movieflix.dto.GenreDTO;
import com.devsuperior.movieflix.services.GenreService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/genres")
public class GenreController {

  private final GenreService service;

  public GenreController(GenreService service) {
    this.service = service;
  }

  @PreAuthorize("hasAnyRole('ROLE_VISITOR', 'ROLE_MEMBER')")
  @GetMapping
  public ResponseEntity<List<GenreDTO>> findAll() {
    List<GenreDTO> list = service.findAll();
    return ResponseEntity.ok().body(list);
  }
}
