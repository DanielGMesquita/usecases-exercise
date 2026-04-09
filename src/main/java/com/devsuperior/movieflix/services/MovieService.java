package com.devsuperior.movieflix.services;

import com.devsuperior.movieflix.dto.MovieCardDTO;
import com.devsuperior.movieflix.dto.MovieDetailsDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.repositories.MovieRepository;
import com.devsuperior.movieflix.services.exceptions.ResourceNotFoundException;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MovieService {
  private final MovieRepository movieRepository;

  public MovieService(MovieRepository movieRepository) {
    this.movieRepository = movieRepository;
  }

  @Transactional(readOnly = true)
  public MovieDetailsDTO findById(Long id) {
    Movie entity =
        movieRepository
            .findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));
    return new MovieDetailsDTO(entity);
  }

  public Page<MovieCardDTO> findAllPaged(Pageable pageable, String genreId) {
    List<Long> genreIdList = null;
    if (genreId != null) {
      List<String> genreIds = List.of(genreId.split(","));
      genreIdList = genreIds.stream().map(Long::parseLong).toList();
    }
    List<Movie> movies = movieRepository.searchMovieByGenre(genreIdList);
    List<MovieCardDTO> movieCardDTOS = movies.stream().map(MovieCardDTO::new).toList();

    return new PageImpl<>(movieCardDTOS, pageable, movieCardDTOS.size());
  }
}
