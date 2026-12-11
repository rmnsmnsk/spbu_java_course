package com.example.helpdesk.controller.tickets;

import com.example.helpdesk.dto.tickets.request.CreateTicketRequest;
import com.example.helpdesk.dto.tickets.request.UpdateStatusRequest;
import com.example.helpdesk.dto.tickets.response.TicketsResponse;
import com.example.helpdesk.service.tickets.TicketsService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tickets")
public class TicketsController {
    private final TicketsService ticketsService;

    public TicketsController(TicketsService ticketsService) {
        this.ticketsService = ticketsService;
    }

    @GetMapping
    public List<TicketsResponse> getAllTickets() {
        return ticketsService.findAll().stream()
                .map(TicketsResponse::from)
                .toList();
    }

    @GetMapping("/{id}")
    public TicketsResponse getTicketById(@PathVariable Long id) {
        return TicketsResponse.from(ticketsService.findById(id));
    }

    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public TicketsResponse createTicket(@RequestBody CreateTicketRequest createTicketRequest) {
        return TicketsResponse.from(ticketsService.create(createTicketRequest));
    }

    @PatchMapping("/{id}/status")
    public TicketsResponse updateStatus(@PathVariable Long id, @RequestBody UpdateStatusRequest updateStatusRequest) {
        return TicketsResponse.from(ticketsService.updateStatus(id, updateStatusRequest));
    }
}
