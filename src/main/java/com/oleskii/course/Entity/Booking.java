package com.oleskii.course.Entity;

import com.oleskii.course.observer.Subject;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
@Entity
@Table(name = "bookings")
public class Booking extends Subject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private LocalDate date;
    private LocalTime time;
    private String status;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    @ManyToOne
    @JoinColumn(name = "master_id")
    private Master master;

    @ManyToMany
    @JoinTable(
            name = "booking_services",
            joinColumns = @JoinColumn(name = "booking_id"),
            inverseJoinColumns = @JoinColumn(name = "service_id")
    )
    private List<Service> services;
    
    @ManyToOne
    @JoinColumn(name = "schedule_id")
    private Schedule schedule;

    public void confirm() {
        this.status = "CONFIRMED";
        notifyObservers("Booking confirmed");
    }

    public void cancel() {
        this.status = "CANCELLED";
        notifyObservers("Booking cancelled");
    }

    public void sendReminder() {
        // Reminder logic
        notifyObservers("Booking reminder");
    }
}
