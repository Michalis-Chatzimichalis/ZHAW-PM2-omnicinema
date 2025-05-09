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
        this.hallId = hallId;
        this.numberOfSeats = numberOfSeats;
        this.seats = seats;
        this.screenings = new ArrayList<>();
    }

    public void addScreening(Screening screening) {
        screenings.add(screening);
    }

    public int getHallId() {
        return hallId;
    }

    public List<Seat> getSeats() {
        return Collections.unmodifiableList(seats);
    }

    List<Screening> getScreenings() {
        return Collections.unmodifiableList(screenings);
    }
}
