package org.example.dto;

import java.util.UUID;

import java.util.UUID;

public class DruzynaListDTO {
    private UUID id;
    private String name;

    public DruzynaListDTO(UUID id, String nazwa) {
        this.id = id;
        this.name = nazwa;
    }

    public DruzynaListDTO() {
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setNazwa(String nazwa) {
        this.name = nazwa;
    }

    public UUID getId() {
        return id;
    }

    public String getNazwa() {
        return name;
    }
}