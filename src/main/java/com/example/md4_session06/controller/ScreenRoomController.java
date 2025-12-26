package com.example.md4_session06.controller;

import com.example.md4_session06.model.dto.ScreenRoomDTO;
import com.example.md4_session06.model.entity.ScreenRoom;
import com.example.md4_session06.service.ScreenRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/screenRooms")
public class ScreenRoomController {
    @Autowired
    private ScreenRoomService screenRoomService;

    @GetMapping
    public ResponseEntity<List<ScreenRoom>> getAllScreenRooms(){
        return new ResponseEntity<>(screenRoomService.getAllScreenRooms(),  HttpStatus.OK);
    }
    @PostMapping("/add")
    public ResponseEntity<?> addScreeRoom(@RequestBody ScreenRoomDTO screenRoomDTO){
        ScreenRoom savedScreenRoom = screenRoomService.save(screenRoomDTO);
        if (savedScreenRoom != null) {
            return new ResponseEntity<>(savedScreenRoom, org.springframework.http.HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Failed to create Screen Room", HttpStatus.BAD_REQUEST);
        }

    }
    @PutMapping("/edit/{id}")
    public ResponseEntity<?> editScreenRoom(@PathVariable Long id, @RequestBody ScreenRoomDTO screenRoomDTO) {
        ScreenRoom updatedScreenRoom = screenRoomService.update(id, screenRoomDTO);
        if (updatedScreenRoom != null) {
            return new ResponseEntity<>(updatedScreenRoom, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Screen Room not found or update failed", HttpStatus.BAD_REQUEST);
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteScreenRoom(@PathVariable Long id) {
        boolean isDeleted = screenRoomService.delete(id);
        if (isDeleted) {
            return new ResponseEntity<>("Screen Room deleted successfully", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Screen Room not found or deletion failed", HttpStatus.BAD_REQUEST);
        }
    }
}
