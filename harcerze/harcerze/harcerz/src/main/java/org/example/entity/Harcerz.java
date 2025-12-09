package org.example.entity;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "harcerze")
public class Harcerz implements Comparable<Harcerz>, Serializable {

    @Id
    private UUID id;

    @Column(name = "imie")
    private String imie;

    @Column(name = "nazwisko")
    private String nazwisko;

    @Enumerated(EnumType.STRING)
    @Column(name = "stopien")
    private StopienHarcerza stopien;

    @Column(name = "druzynaId")
    private UUID druzynaId;


    // ================== KONSTRUKTORY ==================
    public Harcerz() {}

    public Harcerz(UUID id,String imie, String nazwisko, StopienHarcerza stopien, UUID id_druzyny) {
        this.id = id;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.stopien = stopien;
        this.druzynaId = id_druzyny;
    }

    // ================== GETTERY / SETTERY ==================
    public UUID getId() {
        return id;
    }

    public String getImie() {
        return imie;
    }

    public void setImie(String imie) {
        this.imie = imie;
    }

    public String getNazwisko() {
        return nazwisko;
    }

    public void setNazwisko(String nazwisko) {
        this.nazwisko = nazwisko;
    }

    public StopienHarcerza getStopien() {
        return stopien;
    }

    public void setStopien(StopienHarcerza stopien) {
        this.stopien = stopien;
    }

    public UUID getId_druzyny() {
        return druzynaId;
    }

    public void setId_druzyny(UUID id_druzyny) {
        this.druzynaId = id_druzyny;
    }


    // ================== PORÓWNANIA ==================
    @Override
    public int compareTo(Harcerz inny) {
        int przezStopien = this.stopien.compareTo(inny.stopien);
        if (przezStopien != 0) return przezStopien;
        return this.imie.compareTo(inny.imie);
    }

    @Override
    public int hashCode() {
        return Objects.hash(imie, stopien);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Harcerz)) return false;
        Harcerz h = (Harcerz) o;
        return Objects.equals(imie, h.imie) &&
                stopien == h.stopien;
    }

    @Override
    public String toString() {
        return String.format("%s %s (%s), - %s",
                imie, nazwisko, id,stopien);
    }
}
