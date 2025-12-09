package org.example.entity;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "druzyny") // nazwa encji
public class  Druzyna implements Comparable<Druzyna>, Serializable {

    @Id
    @Column(name="id", nullable = false, updatable = false)
    private UUID id;

    @Column(name="name", nullable = false)
    private String name;

    @Column(name="number", nullable = false)
    private int number;

    public Druzyna(UUID id,String nazwaDruzyny, int numerDruzyny){
        this.id = id;
        this.name = nazwaDruzyny;
        this.number = numerDruzyny;
    }
    public Druzyna() {
        // wymagany przez JPA
    }

    public void setNazwaDruzyny(String nazwaDruzyny) {
        this.name = nazwaDruzyny;
    }
    public void setNumerDruzyny(int numerDruzyny) {
        this.number = numerDruzyny;
    }

    public UUID getId() { return id; }
    public String getNazwaDruzyny() {
        return name;
    }
    public int getNumerDruzyny() {
        return number;
    }

    @Override
    public int compareTo(Druzyna other) {
        return Integer.compare(this.number, other.number);
    }
    @Override
    public int hashCode() {
        return Objects.hash(name, number);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Druzyna)) return false;
        Druzyna d = (Druzyna) o;
        return number == d.number &&
                Objects.equals(name, d.name);
    }

    @Override
    public String toString() {
        return "Druzyna{" +
                "id=" + id +
                ", nazwa='" + name + '\'' +
                ", numer=" + number +
                '}';
    }
}