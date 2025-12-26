package com.example.md4_session06.service;

import com.example.md4_session06.model.dto.TicketDTO;
import com.example.md4_session06.model.entity.Ticket;
import com.example.md4_session06.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {
    @Autowired
    private TicketRepository ticketRepository;
    @Autowired
    private ShowTimeService showTimeService;

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }
    public List<Ticket> getTicketsByShowTimeId(Long showTimeId) {
        return ticketRepository.findByShowTimeId(showTimeId);
    }
    public Ticket getTicketById(Long id) {
        return ticketRepository.findTicketById(id);
    }
    public Ticket save(TicketDTO ticketDTO){
	return ticketRepository.save(convertTicketDTOToTicket(ticketDTO));
    }
    public Ticket convertTicketDTOToTicket(TicketDTO ticketDTO){
        return Ticket
                .builder()
                .showTime(showTimeService.findById(ticketDTO.getShowTimeId()))
                .username(ticketDTO.getUsername())
                .phoneNumber(ticketDTO.getPhoneNumber())
                .seatNumber(ticketDTO.getSeatNumber())
                .build();

    }
}
