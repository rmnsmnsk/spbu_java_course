package com.example.helpdesk.entity.tickets;

import jakarta.persistence.*;

import java.util.Date;

@Entity(name = "tickets")
public class TicketsEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String header;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TicketsStatusEnum status;

    @Column(nullable = false)
    private Date created_at;


    public TicketsEntity(Long id, String header, String description, TicketsStatusEnum status, Date created_at) {
        this.id = id;
        this.header = header;
        this.description = description;
        this.status = status;
        this.created_at = created_at;
    }


    public Long getId() {
        return id;
    }

    public String getHeader() {
        return header;
    }

    public String getDescription() {
        return description;
    }

    public TicketsStatusEnum getStatus() {
        return status;
    }

    public Date getCreated_at() {
        return created_at;
    }

    public TicketsEntity() {
    }

    public TicketsEntity(String header, String description) {
        this.header = header;
        this.description = description;
        this.status = TicketsStatusEnum.NEW;
        this.created_at = new Date();
    }

    public void setHeader(String header) {
        this.header = header;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStatus(TicketsStatusEnum status) {
        this.status = status;
    }

    public void setCreated_at(Date created_at) {
        this.created_at = created_at;
    }
}
