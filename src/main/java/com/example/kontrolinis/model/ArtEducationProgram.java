package com.example.kontrolinis.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class ArtEducationProgram {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id;
    String name;
    ProgramType type;
    Integer ParticipantCount;
    LocalDate begins;
    LocalDate ends;
    String instructors;
    Double price;
    Technique technique;

    public ArtEducationProgram(String name, ProgramType type, Integer participantCount, LocalDate begins, LocalDate ends, String instructors, Double price, Technique technique) {
        this.name = name;
        this.type = type;
        ParticipantCount = participantCount;
        this.begins = begins;
        this.ends = ends;
        this.instructors = instructors;
        this.price = price;
        this.technique = technique;
    }

    public Double priceForOne(){
        Double value = price / ParticipantCount;
        return Math.round(value * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return name + " from " + begins + " to " + ends + " price per student: " + this.priceForOne();
    }
}
