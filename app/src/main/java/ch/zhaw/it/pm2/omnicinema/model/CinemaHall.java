package ch.zhaw.it.pm2.omnicinema.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 */
public class CinemaHall {
    private int hallId;
    private int numberOfSeats;
    private List<Seat> seats;
    private List<Screening> screenings;

    public CinemaHall(int hallId, int numberOfSeats, List<Seat> seats) {
        this.hallId = hallId;
        this.numberOfSeats = numberOfSeats;
        this.seats = seats;
        this.screenings = new ArrayList<Screening>();
    }

    private void addScreening(Screening screening) {
        screenings.add(screening);
    }

    private Seat getSeat(char row, int SeatNumber) {
        Seat seat = null;
        for (Seat seat1 : seats) {
            if (seat1.getRow() == row && seat1.getSeatNumber() == SeatNumber) {
                seat = seat1;
                break;
            }
        }
        return seat;
    }

    private boolean isValidSeat(Seat seat, Screening screening) {
        if (!seat.isAvailable()) {
            return false;
        }

        List<Seat> validSeats = screening.getAvailableSeats();
        for (Seat validSeat : validSeats) {
            if (validSeat.getRow() == seat.getRow() && validSeat.getSeatNumber() == seat.getSeatNumber()) {
                return true;
            }
        }

        return false;
    }

    private boolean areSeatsContiguous(List<Seat> seats) {
        if (seats == null || seats.isEmpty()) {
            return false;
        }

        char row = seats.getFirst().getRow();
        for (Seat seat : seats) {
            if (seat.getRow() != row) {
                return false;
            }
        }

        // Sitznummern extrahieren und sortieren
        List<Integer> seatNumbers = new ArrayList<>();
        for (Seat seat : seats) {
            seatNumbers.add(seat.getSeatNumber());
        }
        seatNumbers.sort(Integer::compareTo);

        // Prüfen, ob Sitznummern fortlaufend sind
        for (int i = 1; i < seatNumbers.size(); i++) {
            if (seatNumbers.get(i) != seatNumbers.get(i - 1) + 1) {
                return false;
            }
        }

        return true;
    }


    private int getHallId() {
        return hallId;
    }

    private void setHallId(int hallId) {
        this.hallId = hallId;
    }

    private int getNumberOfSeats() {
        return numberOfSeats;
    }

    private void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public List<Seat> getSeats() {
        return seats;
    }

    private void setSeats(List<Seat> seats) {
        this.seats = seats;
    }

    private List<Screening> getScreenings() {
        return screenings;
    }

    private void setScreenings(List<Screening> screenings) {
        this.screenings = screenings;
    }
}
