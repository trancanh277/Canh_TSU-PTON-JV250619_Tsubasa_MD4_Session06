package com.example.md4_session06.controller;

import com.example.md4_session06.model.dto.TicketDTO;
import com.example.md4_session06.model.entity.Ticket;
import com.example.md4_session06.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketController {
    @Autowired
    private TicketService ticketService;

    @GetMapping
    public ResponseEntity<List<Ticket>> getAllTickets() {
        return new ResponseEntity<>(ticketService.getAllTickets(), HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addTicket(@RequestBody TicketDTO ticketDTO) {
        Ticket savedTicket = ticketService.save(ticketDTO);
        if (savedTicket != null) {
            return new ResponseEntity<>(savedTicket, HttpStatus.CREATED);
        } else {
            return new ResponseEntity<>("Failed to create Ticket", HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<?> editTicket(@PathVariable Long id, @RequestBody TicketDTO ticketDTO) {
        Ticket existingTicket = ticketService.getTicketById(id);
        if (existingTicket != null) {
            existingTicket.setShowTime(ticketService.convertTicketDTOToTicket(ticketDTO).getShowTime());
            existingTicket.setUsername(ticketDTO.getUsername());
            existingTicket.setPhoneNumber(ticketDTO.getPhoneNumber());
            existingTicket.setSeatNumber(ticketDTO.getSeatNumber());
            Ticket updatedTicket = ticketService.save(ticketDTO);
            return new ResponseEntity<>(updatedTicket, HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Ticket not found", HttpStatus.NOT_FOUND);
        }
    }
}
