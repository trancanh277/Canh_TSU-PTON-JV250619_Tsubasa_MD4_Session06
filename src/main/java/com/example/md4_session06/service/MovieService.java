package com.example.md4_session06.service;

import com.example.md4_session06.model.dto.MovieDTO;
import com.example.md4_session06.model.entity.Movie;
import com.example.md4_session06.repository.MovieRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    @Autowired
    private MovieRepository movieRepository;

    public List<Movie> getAllMovies() {
        return movieRepository.findAll();
    }

    public Movie getMovieById(Long id) {
        return movieRepository.findById(id).orElse(null);
    }

    public Movie save(MovieDTO movieDTO) {
        try {
            return movieRepository.save(convertMovieDTOToEntity(movieDTO));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Movie update(Long id, MovieDTO movieDTO) {
        Movie movie = getMovieById(id);
        if (movie != null) {
            movie.setTitle(movieDTO.getTitle());
            movie.setDescription(movieDTO.getDescription());
            movie.setDuration(movieDTO.getDuration());
            return movieRepository.save(movie);

        }
        return null;
    }

        public boolean deleteMovie (Long id){
            Movie movie = getMovieById(id);
            if (movie != null) {
                movieRepository.delete(movie);
                return true;
            }
            return false;
        }
        private Movie convertMovieDTOToEntity (MovieDTO movieDTO){
            return Movie.builder()
                    .title(movieDTO.getTitle())
                    .description(movieDTO.getDescription())
                    .duration(movieDTO.getDuration())
                    .build();
        }
    }
