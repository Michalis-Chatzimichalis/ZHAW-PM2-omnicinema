package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.Seat;
import ch.zhaw.it.pm2.omnicinema.model.Screening;
import ch.zhaw.it.pm2.omnicinema.ui.BookingViewGUI;
import ch.zhaw.it.pm2.omnicinema.observer.SeatObservable;
import ch.zhaw.it.pm2.omnicinema.observer.SeatObserver;

import javafx.fxml.FXML;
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
    }

    public void setupView() {
        view.drawSeats(screening.getCinemaHall().getSeats());

        for (Map.Entry<Button, Seat> entry : view.getSeatButtonMap().entrySet()) {
            Button btn = entry.getKey();
            Seat seat = entry.getValue();

            btn.setOnAction(e -> selectSeats(seat)); // Connect to controller logic
        }

        view.getBookSeatsButton().setOnAction(e -> bookSeats());
    }

    /**
     * This method handles the seat toggle action.
     * It updates the selected seats list and the UI accordingly.
     * @param seat the seat to be toggled
     */
    public boolean selectSeats(Seat seat) {
        if (selectedSeats.contains(seat)) {
            selectedSeats.remove(seat);
            Button seatButton = view.getSeatButton(seat);
            if (seatButton != null) {
                view.updateSeatButtonStyle(seatButton, seat, false);
            }
            view.updateSelectedLabel(selectedSeats.size());
            return true;
        } else if (seat.isAvailable()) {
            selectedSeats.add(seat);
            Button seatButton = view.getSeatButton(seat);
            if (seatButton != null) {
                view.updateSeatButtonStyle(seatButton, seat, true);
            }
            view.updateSelectedLabel(selectedSeats.size());
            return true;
        }
        return false;
    }

    /**
     * This method attempts to book the selected seats.
     * If successful, it clears the selected seats and updates the UI.
     */
    public boolean bookSeats() {
        boolean success = false;
        if (screening.bookSeats(selectedSeats)) {
            view.bookSeats();
            selectedSeats.clear();
            view.updateSelectedLabel(0);
            view.showSuccess("Seats booked successfully ✅");
            success = true;
        } else {
            view.showError("Booking failed. Please try again ❌");
        }
        refreshSeatsView();
        return success;
    }

    /**
     * Refreshes the seat view by re-fetching the available seats.
     */
    private void refreshSeatsView() {
        view.drawSeats(screening.getCinemaHall().getSeats());
    }

    // Update the available seats in the view (this is called by observers)
    public void updateAvailableSeats(List<Seat> newSeats) {
        view.updateAvailableSeats(newSeats);
    }

    // Attach the SeatObserver to the SeatObservable to listen for seat updates
    public void attachSeatObserver(SeatObserver seatObserver) {
        seatObservable.addObserver(seatObserver);
    }

    // Detach the observer (in case of cleanup)
    public void detachSeatObserver(SeatObserver seatObserver) {
        seatObservable.removeObserver(seatObserver);
    }
}
