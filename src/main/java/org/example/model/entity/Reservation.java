package org.example.model.entity;

import java.time.LocalDateTime;

public class Reservation {
    private int id;
    private LocalDateTime date;
    private boolean reserved;
    private LocalDateTime checkIn;
    private LocalDateTime checkOut;



    public int getId() {
        return id;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public boolean isReserved() {
        return reserved;
    }

    public LocalDateTime getCheckIn() {
        return checkIn;
    }

    public LocalDateTime getCheckOut() {
        return checkOut;
    }
}
