package org.example.pruebafx.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "reservations")
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "court_id", nullable = false)
    private Court court;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "time_slot", nullable = false)
    private String timeSlot;

    @Column(name = "total_price")
    private double totalPrice;

    @Enumerated(EnumType.STRING)
    @Column(name = "status")
    private ReservationStatus status;

    // CONSTRUCTOR SIN ARGUMENTOS (OBLIGATORIO)
    public Reservation() {}

    public Reservation(User user, Court court, LocalDate date, String timeSlot) {
        this.user = user;
        this.court = court;
        this.date = date;
        this.timeSlot = timeSlot;
        this.totalPrice = court.getPricePerHour();
        this.status = ReservationStatus.CONFIRMADA;
    }

    public int getId()                  { return id; }
    public User getUser()               { return user; }
    public Court getCourt()             { return court; }
    public LocalDate getDate()          { return date; }
    public String getTimeSlot()         { return timeSlot; }
    public double getTotalPrice()       { return totalPrice; }
    public ReservationStatus getStatus(){ return status; }

    public void setDate(LocalDate date)         { this.date = date; }
    public void setTimeSlot(String timeSlot)    { this.timeSlot = timeSlot; }
    public void setStatus(ReservationStatus s)  { this.status = s; }
}