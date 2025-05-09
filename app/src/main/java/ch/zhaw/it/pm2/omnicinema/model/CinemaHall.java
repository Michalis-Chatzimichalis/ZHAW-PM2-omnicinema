package ch.zhaw.it.pm2.omnicinema.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class CinemaHall {
    private int hallId;
    private final int numberOfSeats;
    private List<Seat> seats;
    private List<Screening> screenings;

    public CinemaHall(int hallId, int numberOfSeats, List<Seat> seats) {
        if (hallId <= 0) {
            throw new IllegalArgumentException("Hall ID must be a positive integer.");
        }
        if (seats == null) {
            throw new NullPointerException("Seats list must not be null.");
        }
        if (seats.isEmpty()) {
            throw new IllegalArgumentException("Seats list must not be empty.");
        }
        this.hallId = hallId;
        this.numberOfSeats = numberOfSeats;
        this.seats = List.copyOf(seats);
        this.screenings = new ArrayList<>();
    }

    public void addScreening(Screening screening) {
        if (screening == null) {
            throw new NullPointerException("Screening cannot be null.");
        }
        if (screenings.contains(screening)) {
            throw new IllegalArgumentException("Duplicate screening is not allowed.");
        }
        screenings.add(screening);
    }

    public int getHallId() {
        return hallId;
    }

    public List<Seat> getSeats() {
        return Collections.unmodifiableList(seats);
    }

    public List<Screening> getScreenings() {
        return Collections.unmodifiableList(screenings);
    }
}
