package com.example.md4_session06.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class TicketDTO {
    private String username;
    private String phoneNumber;
    private Long showTimeId;
    private String seatNumber;
}
