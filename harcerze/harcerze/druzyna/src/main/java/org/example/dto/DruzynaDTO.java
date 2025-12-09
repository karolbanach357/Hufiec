package org.example.dto;

import java.util.UUID;

public class DruzynaDTO {
    private UUID id;
    private String name;
    private int number;

    public DruzynaDTO() {}

    public DruzynaDTO(UUID id, String nazwa, int numer) {
        this.id = id;
        this.name = nazwa;
        this.number = numer;
    }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }

    public String getNazwa() { return name; }
    public void setNazwa(String nazwa) { this.name = nazwa; }

    public int getNumer() { return number; }
    public void setNumer(int numer) { this.number = numer; }
}
