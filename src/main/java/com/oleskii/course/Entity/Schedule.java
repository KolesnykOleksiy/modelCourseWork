package com.oleskii.course.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Entity
@Table(name = "schedules")
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private LocalDate date;
    private LocalTime startTime;
    private Boolean isAvailable;

    @ManyToOne
    @JoinColumn(name = "master_id")
    private Master master;

    public void updateAvailability() {

    }
}
