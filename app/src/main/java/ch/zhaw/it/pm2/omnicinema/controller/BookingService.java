package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.Screening;
import ch.zhaw.it.pm2.omnicinema.model.Seat;
import ch.zhaw.it.pm2.omnicinema.observer.BaseObservable;
import ch.zhaw.it.pm2.omnicinema.observer.Observable;
import ch.zhaw.it.pm2.omnicinema.observer.SeatObserver;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class BookingService {

    private final Screening screening;
    private final List<Seat> selectedSeats = new ArrayList<>();
    private final Observable<List<Seat>> observable = new BaseObservable<>();

    public BookingService(Screening screening) {
        this.screening = screening;
    }

    /**
     * Toggles selection for a given seat.
     * @param seat the seat to toggle
     * @return true if seat is now selected, false if deselected or selection failed
     */
    public boolean toggleSeatSelection(Seat seat) {
        if (screening.selectSeats(List.of(seat))) {
            if (selectedSeats.contains(seat)) {
                selectedSeats.remove(seat);
                return false; // Deselected
            } else {
                selectedSeats.add(seat);
                return true; // Selected
            }
        }
        return false; // Selection failed
    }
    public Observable<List<Seat>> getObservable() {
        return observable;
    }

    /**
     * Attempts to book all currently selected seats.
     * @return true if booking was successful
     */
    public boolean bookSeats() {
        return screening.bookSeats(selectedSeats);
    }

    /**
     * Returns a copy of currently selected seats.
     * @return list of selected seats
     */
    public List<Seat> getSelectedSeats() {
        return new ArrayList<>(selectedSeats);
    }

    /**
     * Clears all selected seats.
     */
    public void clearSelectedSeats() {
        selectedSeats.clear();
    }

    /**
     * Returns a formatted string of currently selected seats.
     * @return formatted seat list (e.g., "Row 1, Seat 2")
     */
    public String getFormattedSelectedSeats() {
        return selectedSeats.stream()
                .sorted(Comparator.comparingInt(Seat::getRow).thenComparingInt(Seat::getSeatNumber))
                .map(seat -> "Row " + seat.getRow() + ", Seat " + seat.getSeatNumber())
                .collect(Collectors.joining("\n"));
    }
}