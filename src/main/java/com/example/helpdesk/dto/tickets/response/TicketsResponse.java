package com.example.helpdesk.dto.tickets.response;

import com.example.helpdesk.entity.tickets.TicketsEntity;
import com.example.helpdesk.entity.tickets.TicketsStatusEnum;

public record TicketsResponse(Long id, String header, String description, TicketsStatusEnum status, String created_at) {
    public static TicketsResponse from(TicketsEntity ticketsEntity) {
        return new TicketsResponse(ticketsEntity.getId(), ticketsEntity.getHeader(), ticketsEntity.getDescription(), ticketsEntity.getStatus(), ticketsEntity.getCreated_at().toString());
    }
}
