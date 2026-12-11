package com.example.helpdesk.dto.tickets.request;

import com.example.helpdesk.entity.tickets.TicketsStatusEnum;

public record UpdateStatusRequest(TicketsStatusEnum status) {
}
