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
        LocalDateTime screeningDateTime = LocalDateTime.of(screeningDate, screeningTime);
        return screeningDateTime.isAfter(LocalDateTime.now());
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

    public Film getFilm() {
        return film;
    }

    private void setFilm(Film film) {
        this.film = film;
    }

    public LocalDate getScreeningDate() {
        return screeningDate;
    }

    private void setScreeningDate(LocalDate screeningDate) {
        this.screeningDate = screeningDate;
    }
    public LocalTime getScreeningTime() {
        return screeningTime;
    }

    private void setScreeningTime(LocalTime screeningTime) {
        this.screeningTime = screeningTime;
    }

    private void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }
}

