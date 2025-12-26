package com.example.md4_session06.controller;

import com.example.md4_session06.model.dto.MovieDTO;
import com.example.md4_session06.model.entity.Movie;
import com.example.md4_session06.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {
    @Autowired
    private MovieService movieService;

    @GetMapping
    public ResponseEntity<List<Movie>> getAllMovies(){
        return new ResponseEntity<>(movieService.getAllMovies(), HttpStatus.OK);
    }
    @PostMapping("/add")
    public ResponseEntity<?> addMovie(@RequestBody MovieDTO movieDTO){
        Movie movie = movieService.save(movieDTO);
        if(movie != null){
            return  new ResponseEntity<>("Movie added successfully", HttpStatus.CREATED);
        }else {
            return  new ResponseEntity<>("Failed to add movie", HttpStatus.BAD_REQUEST);
        }
    }
    @PutMapping("/edit/{id}")
    public ResponseEntity<?> editMovie(@PathVariable Long id, @RequestBody MovieDTO movieDTO){
        Movie updateMovie = movieService.update(id, movieDTO);
        if(updateMovie != null){
            return  new ResponseEntity<>(updateMovie, HttpStatus.OK);
        }else {
            return  new ResponseEntity<>("update failed", HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteMovie(@PathVariable Long id) {
        boolean isDeleted = movieService.deleteMovie(id);
        if (isDeleted) {
            return new ResponseEntity<>("Movie deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Failed to delete movie", HttpStatus.BAD_REQUEST);
        }
    }

}
