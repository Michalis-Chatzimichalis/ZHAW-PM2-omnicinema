package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.Screening;
import ch.zhaw.it.pm2.omnicinema.model.Seat;
import ch.zhaw.it.pm2.omnicinema.observer.SeatObservable;
import ch.zhaw.it.pm2.omnicinema.observer.SeatObserver;
import ch.zhaw.it.pm2.omnicinema.ui.BookingViewGUI;
import javafx.scene.control.Button;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class BookingController {

    private final BookingViewGUI view;
    private final Screening screening;
    private final List<Seat> selectedSeats = new ArrayList<>();
    private final SeatObservable seatObservable = new SeatObservable();

    public BookingController(BookingViewGUI view, Screening screening) {
        this.view = view;
        this.screening = screening;
        seatObservable.addObserver(new SeatObserver(view));
    }

    /**
     * This method sets up the view by drawing the seats and adding action listeners to the buttons.
     */
    public void setupView() {
        view.drawSeats(screening.getCinemaHall().getSeats());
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
        if (screening.selectSeats(List.of(seat))) {
            if (selectedSeats.contains(seat)) {
                selectedSeats.remove(seat);
            } else {
                selectedSeats.add(seat);
            }
            updateSeatButtonStyle(seat, selectedSeats.contains(seat));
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
            String bookedSeats = formatSelectedSeats();
            view.bookSeats();
            selectedSeats.clear();
            view.updateSelectedLabel(0);
            view.showSuccess("Seats booked successfully ✅\n" + bookedSeats);
            setupView();
        } else {
            view.showError("Booking failed. Please try again ❌");
        }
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

    private String formatSelectedSeats() {
        return selectedSeats.stream()
                .sorted(Comparator.comparingInt(Seat::getRow).thenComparingInt(Seat::getSeatNumber))
                .map(seat -> "Row " + seat.getRow() + ", Seat " + seat.getSeatNumber())
                .collect(Collectors.joining("\n"));
    }
}
