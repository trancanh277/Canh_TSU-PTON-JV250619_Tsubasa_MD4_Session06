package com.example.md4_session06.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class ScreenRoomDTO {
    private Long id;
    private String name;
    private Integer capacity;
    private String type;
    private Long cinemaId;
}
