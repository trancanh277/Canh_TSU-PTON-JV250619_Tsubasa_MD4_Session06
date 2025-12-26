package com.example.md4_session06.service;

import com.example.md4_session06.model.dto.ShowTimeDTO;
import com.example.md4_session06.model.entity.ShowTime;
import com.example.md4_session06.repository.ShowTimeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowTimeService {
    @Autowired
    private ShowTimeRepository showTimeRepository;
    @Autowired
    private MovieService movieService;
    @Autowired
    private ScreenRoomService screenRoomService;

    public List<ShowTime> getAllShowTimes() {
        return showTimeRepository.findAll();
    }
    public ShowTime findById(Long id) {
        return showTimeRepository.findById(id).orElse(null);
    }

    public ShowTime save (ShowTimeDTO showTimeDTO){
        try {
            return showTimeRepository.save(convertShowTimeDTOToShowTime(showTimeDTO));
        }catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    public ShowTime uppdate(Long id, ShowTimeDTO showTimeDTO){
        ShowTime existingShowTime = findById(id);
        if (existingShowTime != null) {
            ShowTime updatedShowTime = convertShowTimeDTOToShowTime(showTimeDTO);
            updatedShowTime.setId(existingShowTime.getId());
            return showTimeRepository.save(updatedShowTime);
        } else {
            return null;
        }
    }
    public boolean delete (Long id){
        ShowTime existingShowTime = findById(id);
        if (existingShowTime != null) {
            showTimeRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
	public ShowTime convertShowTimeDTOToShowTime(ShowTimeDTO showTimeDTO){
        return  ShowTime.builder()
                .movie(movieService.getMovieById(showTimeDTO.getMovieId()))
                .screenRoom(screenRoomService.getScreenRoomById(showTimeDTO.getScreenRoomId()))
                .showTime(showTimeDTO.getShowTime())
                .build();

    }
}
