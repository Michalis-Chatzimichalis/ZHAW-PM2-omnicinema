package ch.zhaw.it.pm2.omnicinema.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

/**
 *
 */
public class Screening {
    private CinemaHall cinemaHall;
    private Film film;
    private LocalDate screeningDate;
    private LocalTime screeningTime;
    private LocalTime endTime;

    public Screening(CinemaHall cinemaHall, Film film, LocalDate screeningDate, LocalTime screeningTime, LocalTime endTime) {
        if (cinemaHall == null) {
            throw new NullPointerException("CinemaHall cannot be null.");
        }
        if (film == null) {
            throw new NullPointerException("Film cannot be null.");
        }
        if (screeningDate == null) {
            throw new NullPointerException("Screening date cannot be null.");
        }
        if (screeningTime == null) {
            throw new NullPointerException("Screening time cannot be null.");
        }
        if (endTime == null) {
            throw new NullPointerException("End time cannot be null.");
        }
        this.cinemaHall = cinemaHall;
        this.film = film;
        this.screeningDate = screeningDate;
        this.screeningTime = screeningTime;
        this.endTime = endTime;
    }

    public boolean selectSeats(List<Seat> selectedSeats) {
        if (selectedSeats == null || selectedSeats.isEmpty()) {
            return false;
        }

        for (Seat seat : selectedSeats) {
            if (!isSeatAvailable(seat)) {
                return false;
            }
        }

        return true;
    }

    public boolean bookSeats(List<Seat> selectedSeats) {
        if (!selectSeats(selectedSeats)) {
            return false;
        }

        for (Seat seat : selectedSeats) {
            seat.setSeatStatus(SeatStatus.BOOKED);
        }

        return true;
    }


    public LocalTime getEndTime() {
        return endTime;
    }

    public List<Seat> getAvailableSeats() {
        List<Seat> availableSeats = new ArrayList<>();
        for (Seat seat : cinemaHall.getSeats()) {
            if (seat.isAvailable()) {
                availableSeats.add(seat);
            }
        }
        return availableSeats;
    }

    public int getNrOfAvailableSeats() {
        return getAvailableSeats().size();
    }

    private boolean isSeatAvailable(Seat seat) {
        if (seat == null) {
            return false;
        }

        return cinemaHall.getSeats().contains(seat) && seat.getSeatStatus() == SeatStatus.FREE;
    }

    public boolean isScreeningInFuture() {
        LocalDateTime screeningDateTime = LocalDateTime.of(screeningDate, screeningTime);
        return screeningDateTime.isAfter(LocalDateTime.now());
    }

    public CinemaHall getCinemaHall() {
        return cinemaHall;
    }

    public Film getFilm() {
        return film;
    }

    public LocalDate getScreeningDate() {
        return screeningDate;
    }

    public LocalTime getScreeningTime() {
        return screeningTime;
    }

}
