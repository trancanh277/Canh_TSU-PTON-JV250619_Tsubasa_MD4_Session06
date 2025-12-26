package com.example.md4_session06.service;

import com.example.md4_session06.model.dto.CinemaDTO;
import com.example.md4_session06.model.entity.Cinema;
import com.example.md4_session06.repository.CinemaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CinemaService {
    @Autowired
    private CinemaRepository cinemaRepository;

    public List<Cinema> getAllCinemas() {
        return cinemaRepository.findAll();
    }

    public Cinema findById(Long id) {
        return cinemaRepository.findById(id).orElse(null);
    }

    public Cinema save(CinemaDTO cinemaDTO) {
        try{
            return cinemaRepository.save(convertCinemaDTOToCinema(cinemaDTO));
    }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }
    public Cinema updateCinema(Long id, CinemaDTO cinemaDTO){
    	Cinema cinema = findById(id);
    	if(cinema != null){
            Cinema updatedCinema = convertCinemaDTOToCinema(cinemaDTO);
            updatedCinema.setId(cinema.getId());
            return cinemaRepository.save(updatedCinema);
        }else {
            return null;
        }
    }
    public boolean deleteCinema(Long id){
        Cinema cinema = findById(id);
        if(cinema != null){
            cinemaRepository.deleteById(id);
            return true;
        }else {
            return false;
        }
    }
    public Cinema convertCinemaDTOToCinema(CinemaDTO cinemaDTO){
        Cinema cinema = Cinema.builder()
                .capacity(cinemaDTO.getCapacity())
                .name(cinemaDTO.getName())
                .location(cinemaDTO.getLocation())
                .build();
        return cinema;
    }

}
