package com.example.helpdesk.repository;

import com.example.helpdesk.entity.tickets.TicketsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketsRepository extends JpaRepository<TicketsEntity, Long> {

}
