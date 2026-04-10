package com.devsuperior.movieflix.services;

import com.devsuperior.movieflix.dto.ReviewDTO;
import com.devsuperior.movieflix.entities.Movie;
import com.devsuperior.movieflix.entities.Review;
import com.devsuperior.movieflix.entities.User;
import com.devsuperior.movieflix.repositories.MovieRepository;
import com.devsuperior.movieflix.repositories.ReviewRepository;
import com.devsuperior.movieflix.services.exceptions.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ReviewService {
  private final ReviewRepository reviewRepository;
  private final MovieRepository movieRepository;
  private final AuthService authService;

  private static final String PRODUCT_NOT_FOUND = "Review not found";

  public ReviewService(
      ReviewRepository reviewRepository,
      MovieRepository movieRepository,
      AuthService authService) {
    this.reviewRepository = reviewRepository;
    this.movieRepository = movieRepository;
    this.authService = authService;
  }

  @Transactional
  public ReviewDTO insertReview(ReviewDTO reviewDTO) {
    Review reviewEntity = new Review();
    dtoToEntity(reviewDTO, reviewEntity);

    reviewEntity = reviewRepository.save(reviewEntity);

    return new ReviewDTO(reviewEntity);
  }

  private void dtoToEntity(ReviewDTO reviewDTO, Review reviewEntity) {
    User user = authService.authenticated();

    Movie movie =
        movieRepository
            .findById(reviewDTO.getMovieId())
            .orElseThrow(() -> new ResourceNotFoundException("Movie not found"));

    reviewEntity.setText(reviewDTO.getText());
    reviewEntity.setText(reviewDTO.getText());
    reviewEntity.setMovie(movie);
    reviewEntity.setUser(user);
  }
}
