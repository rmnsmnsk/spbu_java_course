package com.example.helpdesk.service.tickets;

import com.example.helpdesk.dto.tickets.request.CreateTicketRequest;
import com.example.helpdesk.dto.tickets.request.UpdateStatusRequest;
import com.example.helpdesk.entity.tickets.TicketsEntity;
import com.example.helpdesk.repository.TicketsRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class TicketsService {
    private final TicketsRepository ticketsRepository;

    public TicketsService(TicketsRepository ticketsRepository) {
        this.ticketsRepository = ticketsRepository;
    }

    public List<TicketsEntity> findAll() {
        return ticketsRepository.findAll();
    }

    public TicketsEntity findById(Long id) {
        return ticketsRepository
                .findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public TicketsEntity create(CreateTicketRequest createTicketRequest) {
        TicketsEntity ticketsEntity = new TicketsEntity(createTicketRequest.header(), createTicketRequest.description());
        return ticketsRepository.save(ticketsEntity);
    }

    public TicketsEntity updateStatus(Long id, UpdateStatusRequest updateStatusRequest) {
        Optional<TicketsEntity> ticketsEntityOptional = ticketsRepository.findById(id);

        if (ticketsEntityOptional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        TicketsEntity ticketsEntity = ticketsEntityOptional.get();
        ticketsEntity.setStatus(updateStatusRequest.status());

        return ticketsRepository.save(ticketsEntity);
    }
}
