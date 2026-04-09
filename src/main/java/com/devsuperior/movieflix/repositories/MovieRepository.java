package com.devsuperior.movieflix.repositories;

import com.devsuperior.movieflix.entities.Movie;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

  @Query(
      """
        SELECT DISTINCT obj
        FROM Movie obj
        INNER JOIN obj.genre gen
        WHERE (:genreIdList IS NULL OR gen.id IN :genreIdList)
        ORDER BY obj.title
      """)
  List<Movie> searchMovieByGenre(List<Long> genreIdList);
}
