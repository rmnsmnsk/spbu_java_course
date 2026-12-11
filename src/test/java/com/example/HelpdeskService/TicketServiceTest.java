package com.example.HelpdeskService;

import com.example.helpdesk.dto.tickets.request.CreateTicketRequest;
import com.example.helpdesk.dto.tickets.request.UpdateStatusRequest;
import com.example.helpdesk.entity.tickets.TicketsEntity;
import com.example.helpdesk.entity.tickets.TicketsStatusEnum;
import com.example.helpdesk.repository.TicketsRepository;
import com.example.helpdesk.service.tickets.TicketsService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.web.server.ResponseStatusException;

import java.util.Date;
import java.util.List;
import java.util.Optional;


public class TicketServiceTest {
    private TicketsRepository ticketsRepository = null;
    private TicketsService ticketsService = null;

    @BeforeEach
    public void init() {
        ticketsRepository = Mockito.mock(TicketsRepository.class);
        ticketsService = new TicketsService(ticketsRepository);
    }

    @Test
    public void findAllEmptyTest() {
        Mockito.when(ticketsRepository.findAll()).thenReturn(List.of());

        Assertions.assertEquals(List.of(), ticketsService.findAll());
    }

    @Test
    public void findAllNotEmptyTest() {
        Date date = new Date();
        List<TicketsEntity> expected = List.of(
                new TicketsEntity(1L, "header1", "description1", TicketsStatusEnum.NEW, date),
                new TicketsEntity(2L, "header2", "description2", TicketsStatusEnum.CLOSED, date),
                new TicketsEntity(3L, "header3", "description3", TicketsStatusEnum.IN_PROGRESS, date),
                new TicketsEntity(4L, "header4", "description4", TicketsStatusEnum.NEW, date)
        );
        Mockito.when(ticketsRepository.findAll()).thenReturn(expected);

        Assertions.assertEquals(expected, ticketsService.findAll());
    }

    @Test
    public void findByIdRaiseNotFoundException() {
        Long id = 5L;
        Mockito.when(ticketsRepository.findById(id)).thenReturn(Optional.empty());


        Assertions.assertThrows(ResponseStatusException.class, () -> ticketsService.findById(id));
    }

    @Test
    public void findByIdSuccessTest() {
        Long id = 5L;
        TicketsEntity ticketsEntity =  new TicketsEntity(id, "header1", "description1", TicketsStatusEnum.NEW, new Date());

        Mockito.when(ticketsRepository.findById(id)).thenReturn(Optional.of(ticketsEntity));


        Assertions.assertEquals(ticketsEntity, ticketsService.findById(id));
    }

    @Test
    public void createTicketTest() {
        Long id = 5L;
        CreateTicketRequest createTicketRequest = new CreateTicketRequest("header1", "description1");
        Date date = new Date();

        TicketsEntity expected =  new TicketsEntity(id, createTicketRequest.header(), createTicketRequest.description(), TicketsStatusEnum.NEW, date);
        Mockito.when(ticketsRepository.save(Mockito.any(TicketsEntity.class))).thenReturn(expected);

        TicketsEntity actual = ticketsService.create(createTicketRequest);

        Mockito.verify(ticketsRepository).save(Mockito.any(TicketsEntity.class));
        Assertions.assertEquals(expected.getId(), actual.getId());
        Assertions.assertEquals(expected.getHeader(), actual.getHeader());
        Assertions.assertEquals(expected.getDescription(), actual.getDescription());
        Assertions.assertEquals(expected.getStatus(), actual.getStatus());
        Assertions.assertEquals(expected.getCreated_at(), actual.getCreated_at());
    }

    @Test
    public void updateStatusNotFountExceptionTest() {
        UpdateStatusRequest updateStatusRequest = new UpdateStatusRequest(TicketsStatusEnum.CLOSED);
        Long id = 5L;

        Mockito.when(ticketsRepository.findById(id)).thenReturn(Optional.empty());


        Assertions.assertThrows(ResponseStatusException.class, () -> ticketsService.updateStatus(id, updateStatusRequest));
    }

    @Test
    public void updateStatusFoundTest() {
        UpdateStatusRequest updateStatusRequest = new UpdateStatusRequest(TicketsStatusEnum.CLOSED);
        Long id = 5L;
        Date date = new Date();

        TicketsEntity ticketsEntity =  new TicketsEntity(id, "header1", "description1", TicketsStatusEnum.NEW, date);

        Mockito.when(ticketsRepository.findById(id)).thenReturn(Optional.of(ticketsEntity));

        TicketsEntity expected = new TicketsEntity(id, "header1", "description1", updateStatusRequest.status(), date);
        Mockito.when(ticketsRepository.save(Mockito.any(TicketsEntity.class))).thenReturn(expected);

        TicketsEntity actual = ticketsService.updateStatus(id, updateStatusRequest);

        Mockito.verify(ticketsRepository).save(ticketsEntity);
        Assertions.assertEquals(expected.getId(), actual.getId());
        Assertions.assertEquals(expected.getHeader(), actual.getHeader());
        Assertions.assertEquals(expected.getDescription(), actual.getDescription());
        Assertions.assertEquals(updateStatusRequest.status(), actual.getStatus());
        Assertions.assertEquals(expected.getCreated_at(), actual.getCreated_at());
    }
}
