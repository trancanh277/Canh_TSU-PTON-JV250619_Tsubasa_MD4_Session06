package com.example.md4_session06.controller;

import com.example.md4_session06.model.dto.CinemaDTO;
import com.example.md4_session06.model.entity.Cinema;
import com.example.md4_session06.service.CinemaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cinemas")
public class CinemaController {
    @Autowired
    private CinemaService cinemaService;

    @GetMapping
    public ResponseEntity<List<Cinema>> getAllCinemas(){
        return new ResponseEntity<>(cinemaService.getAllCinemas(), HttpStatus.OK);
    }
    @PostMapping("/add")
    public ResponseEntity<?> addCinema(@RequestBody CinemaDTO cinemaDTO){
        return new ResponseEntity<>(cinemaService.save(cinemaDTO), HttpStatus.CREATED);
    }
    @PutMapping("/edit/{id}")
    public ResponseEntity<?> editCinema(@PathVariable Long id, @RequestBody CinemaDTO cinemaDTO){
         Cinema updatedCinema = cinemaService.updateCinema(id, cinemaDTO);
            if(updatedCinema != null){
                return new ResponseEntity<>(updatedCinema, HttpStatus.OK);
            }else {
                return new ResponseEntity<>("Update cinema failed", HttpStatus.BAD_REQUEST);
            }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteCinema(@PathVariable Long id) {
        boolean isDeleted = cinemaService.deleteCinema(id);
        if (isDeleted) {
            return new ResponseEntity<>("Delete cinema successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Delete cinema failed", HttpStatus.BAD_REQUEST);
        }
    }

}
