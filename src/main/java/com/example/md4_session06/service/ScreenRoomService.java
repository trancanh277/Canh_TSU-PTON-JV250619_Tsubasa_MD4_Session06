package com.example.md4_session06.service;

import com.example.md4_session06.model.dto.ScreenRoomDTO;
import com.example.md4_session06.model.entity.ScreenRoom;
import com.example.md4_session06.repository.ScreenRoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScreenRoomService {
    @Autowired
    private ScreenRoomRepository screenRoomRepository;
    @Autowired
    private CinemaService cinemaService;

    public List<ScreenRoom> getAllScreenRooms() {
        return screenRoomRepository.findAll();
    }

    public ScreenRoom getScreenRoomById(Long id) {
        return screenRoomRepository.findById(id).orElse(null);
    }

    public ScreenRoom save(ScreenRoomDTO screenRoomDTO) {
        try {
            return screenRoomRepository.save(convertScreenRoomDTOToScreenRoom(screenRoomDTO));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public ScreenRoom update(Long id, ScreenRoomDTO screenRoomDTO) {
        ScreenRoom existingScreenRoom = getScreenRoomById(id);
        if (existingScreenRoom != null) {
            ScreenRoom updatedScreenRoom = convertScreenRoomDTOToScreenRoom(screenRoomDTO);
            updatedScreenRoom.setId(id);
            try {
                return screenRoomRepository.save(updatedScreenRoom);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        } else {
            return null;
        }
    }
    public boolean delete(Long id) {
        ScreenRoom existingScreenRoom = getScreenRoomById(id);
        if (existingScreenRoom != null) {
            try {
                screenRoomRepository.deleteById(id);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        } else {
            return false;
        }
    }

    public ScreenRoom convertScreenRoomDTOToScreenRoom(ScreenRoomDTO screenRoomDTO) {
        return ScreenRoom.builder()
                .name(screenRoomDTO.getName())
                .capacity(screenRoomDTO.getCapacity())
                .type(screenRoomDTO.getType())
                .cinema(cinemaService.findById(screenRoomDTO.getCinemaId()))
                .build();
    }
}
