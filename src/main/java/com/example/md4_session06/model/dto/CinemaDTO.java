package com.example.md4_session06.model.dto;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class CinemaDTO {
    private String name;
    private String location;
    private Integer capacity;
}
