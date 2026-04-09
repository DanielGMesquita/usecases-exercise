package com.devsuperior.movieflix.controllers;

import com.devsuperior.movieflix.dto.MovieCardDTO;
import com.devsuperior.movieflix.dto.MovieDetailsDTO;
import com.devsuperior.movieflix.services.MovieService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/movies")
public class MovieController {
  private final MovieService movieService;

  public MovieController(MovieService movieService) {
    this.movieService = movieService;
  }

  @PreAuthorize("hasAnyRole('ROLE_VISITOR', 'ROLE_MEMBER')")
  @GetMapping(value = "/{id}")
  public ResponseEntity<MovieDetailsDTO> findById(@PathVariable Long id) {
    MovieDetailsDTO dto = movieService.findById(id);
    return ResponseEntity.ok().body(dto);
  }

  @PreAuthorize("hasAnyRole('ROLE_VISITOR', 'ROLE_MEMBER')")
  @GetMapping
  public ResponseEntity<Page<MovieCardDTO>> findByGenre(
      Pageable pageable, @RequestParam(value = "genreId", required = false) String genreId) {
    Page<MovieCardDTO> list = movieService.findAllPaged(pageable, genreId);
    return ResponseEntity.ok().body(list);
  }
}
