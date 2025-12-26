package com.example.md4_session06.controller;

import com.example.md4_session06.model.dto.ShowTimeDTO;
import com.example.md4_session06.model.entity.ShowTime;
import com.example.md4_session06.service.ShowTimeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/showTimes")
public class ShowTimeController {
    @Autowired
    private ShowTimeService showTimeService;

    @GetMapping
    public ResponseEntity<List<ShowTime>> getAllShowTimes() {
        return new ResponseEntity<>(showTimeService.getAllShowTimes(), HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addShowTime(@PathVariable Long id, @RequestBody ShowTimeDTO showTimeDTO) {
        ShowTime savedShowTime = showTimeService.save(showTimeDTO);
        if (savedShowTime != null) {
            return new ResponseEntity<>(savedShowTime, org.springframework.http.HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Failed to create Show Time", HttpStatus.BAD_REQUEST);
        }

    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<?> editShowTime(@PathVariable Long id, @RequestBody ShowTimeDTO showTimeDTO) {
        ShowTime updatedShowTime = showTimeService.uppdate(id, showTimeDTO);
        if (updatedShowTime != null) {
            return new ResponseEntity<>(updatedShowTime, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Show Time not found or update failed", HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteShowTime(@PathVariable Long id) {
        boolean isDeleted = showTimeService.delete(id);
        if (isDeleted) {
            return new ResponseEntity<>("Show Time deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Show Time not found or deletion failed", HttpStatus.BAD_REQUEST);
        }

    }
}

