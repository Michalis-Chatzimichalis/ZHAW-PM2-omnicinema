package ch.zhaw.it.pm2.omnicinema.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 */
public class Screening {
    private CinemaHall cinemaHall;
    private Film film;
    private LocalDate screeningTime;
    private LocalDate endTime;

    public Screening(CinemaHall cinemaHall, Film film, LocalDate screeningTime, LocalDate endTime) {
        this.cinemaHall = cinemaHall;
        this.film = film;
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


    public LocalDate getEndTime() {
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

    private int getNrOfAvailableSeats() {
        return getAvailableSeats().size();
    }

    private boolean isSeatAvailable(Seat seat) {
        for (Seat available : getAvailableSeats()) {
            if (available.getRow() == seat.getRow() && available.getSeatNumber() == seat.getSeatNumber()) {
                return true;
            }
        }
        return false;
    }

    public boolean isScreeningInFuture() {
        return screeningTime.isAfter(LocalDate.now());
    }

    private boolean isBookingAllowed(List<Seat> seats) {
        return isScreeningInFuture() && selectSeats(seats);
    }

    private CinemaHall getCinemaHall() {
        return cinemaHall;
    }

    private void setCinemaHall(CinemaHall cinemaHall) {
        this.cinemaHall = cinemaHall;
    }

    private Film getFilm() {
        return film;
    }

    private void setFilm(Film film) {
        this.film = film;
    }

    private LocalDate getScreeningTime() {
        return screeningTime;
    }

    private void setScreeningTime(LocalDate screeningTime) {
        this.screeningTime = screeningTime;
    }

    private void setEndTime(LocalDate endTime) {
        this.endTime = endTime;
    }
}

