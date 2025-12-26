package com.example.md4_session06.repository;

import com.example.md4_session06.model.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByShowTimeId(Long showTimeId);
    @Query("select t from Ticket t where t.id = :id")
    Ticket findTicketById(@Param("id")Long id);
}
