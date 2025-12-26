package com.example.md4_session06.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
@Entity
@Table(name = "tickets")
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String phoneNumber;
    @ManyToOne
    @JoinColumn(name = "show_time_id")
    private ShowTime showTime;
    private String seatNumber;

    public String generateTicketID(){
    String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
    StringBuilder ticketID = new StringBuilder();

    String DatePart = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
    ticketID.append(DatePart);
    for (int i = 0; i < 6; i++) {
        ticketID.append(chars.charAt(random.nextInt(chars.length())));
    }
    return ticketID.toString();
    }
}
