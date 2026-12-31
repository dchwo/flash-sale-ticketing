package com.example.ticketing;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "events")
public class Event {

    @Id
    private int id;
    private String name;
    private int seatsLeft;

    protected Event() {
    }

    public int getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }

    public int getSeatsLeft() {
        return seatsLeft;
    }

    public void bookSeat() {
        if (seatsLeft <= 0) {
            throw new IllegalStateException("Sold out");
        }
        seatsLeft = seatsLeft - 1;
    }
}
