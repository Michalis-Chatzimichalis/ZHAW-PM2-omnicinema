package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.Seat;
import ch.zhaw.it.pm2.omnicinema.model.Screening;
import ch.zhaw.it.pm2.omnicinema.ui.BookingViewGUI;
import ch.zhaw.it.pm2.omnicinema.observer.SeatObservable;
import ch.zhaw.it.pm2.omnicinema.observer.SeatObserver;

import javafx.scene.control.Button;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class BookingController {

    private final BookingViewGUI view;
    private final Screening screening;
    private final List<Seat> selectedSeats = new ArrayList<>();
    private final SeatObservable seatObservable = new SeatObservable();

    public BookingController(BookingViewGUI view, Screening screening) {
        this.view = view;
        this.screening = screening;
        seatObservable.addObserver(new SeatObserver(view));  // Registering SeatObserver to listen for seat changes
    }

    public void setupView() {
        view.drawSeats(screening.getCinemaHall().getSeats());

        // Set up seat button listeners and the book seats button
        for (Map.Entry<Button, Seat> entry : view.getSeatButtonMap().entrySet()) {
            Button btn = entry.getKey();
            Seat seat = entry.getValue();

            btn.setOnAction(e -> selectSeats(seat));
        }

        view.getBookSeatsButton().setOnAction(e -> bookSeats());
    }

    /**
     * This method handles the seat toggle action.
     * It updates the selected seats list and the UI accordingly.
     *
     * @param seat the seat to be toggled
     */
    public void selectSeats(Seat seat) {
        if (selectedSeats.contains(seat)) {
            selectedSeats.remove(seat);
            updateSeatButtonStyle(seat, false);
            view.updateSelectedLabel(selectedSeats.size());
            view.getBookSeatsButton().setDisable(selectedSeats.isEmpty());
        } else if (seat.isAvailable()) {
            selectedSeats.add(seat);
            updateSeatButtonStyle(seat, true);
            view.updateSelectedLabel(selectedSeats.size());
            view.getBookSeatsButton().setDisable(selectedSeats.isEmpty());
        }
    }

    /**
     * This method attempts to book the selected seats.
     * If successful, it clears the selected seats and updates the UI.
     */
    public void bookSeats() {
        if (screening.bookSeats(selectedSeats)) {
            view.bookSeats();
            selectedSeats.clear();
            view.updateSelectedLabel(0);
            view.showSuccess("Seats booked successfully ✅");
            setupView();
        } else {
            view.showError("Booking failed. Please try again ❌");
        }
    }

    // Attach the SeatObserver to the SeatObservable to listen for seat updates
    public void attachSeatObserver(SeatObserver seatObserver) {
        seatObservable.addObserver(seatObserver);
    }

    // Detach the observer (in case of cleanup)
    public void detachSeatObserver(SeatObserver seatObserver) {
        seatObservable.removeObserver(seatObserver);
    }

    /**
     * Updates the seat button style based on whether the seat is selected or not.
     * @param seat the seat being updated
     * @param isSelected whether the seat is selected
     */
    private void updateSeatButtonStyle(Seat seat, boolean isSelected) {
        Button seatButton = view.getSeatButton(seat);
        if (seatButton != null) {
            view.updateSeatButtonStyle(seatButton, seat, isSelected);
        }
    }

    private String formatSeatList(List<Seat> seats) {
        return seats.stream()
                .map(seat -> "" + seat.getRow() + seat.getSeatNumber())
                .reduce((s1, s2) -> s1 + ", " + s2)
                .orElse("None");
    }
}
