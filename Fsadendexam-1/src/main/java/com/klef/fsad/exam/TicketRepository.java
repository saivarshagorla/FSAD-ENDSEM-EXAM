package com.klef.fsad.exam;

import org.springframework.data.jpa.repository.*;
import org.springframework.transaction.annotation.Transactional;

public interface TicketRepository extends JpaRepository<Ticket, Integer> 
{
    @Transactional
    @Modifying
    @Query("update Ticket t set t.name=?1, t.status=?2 where t.id=?3")
    int updateTicket(String name, String status, int id);
}