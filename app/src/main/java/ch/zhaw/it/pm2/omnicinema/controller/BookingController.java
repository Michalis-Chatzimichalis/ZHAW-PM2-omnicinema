package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.Screening;
import ch.zhaw.it.pm2.omnicinema.model.Seat;
import ch.zhaw.it.pm2.omnicinema.ui.BookingViewGUI;

import java.util.List;

public class BookingController {

    private BookingViewGUI view;
    private Screening screening;

    public BookingController(BookingViewGUI view, Screening screening) {
        this.view = view;
        this.screening = screening;
    }

    public void selectSeats(List<Seat> selectedSeats){
        if (screening.selectSeats(selectedSeats)) {
            view.updateAvailableSeats(screening.getAvailableSeats());
        } else {
            view.showError("Some selected seats are not available.");
        }
    }

    public boolean bookSeats(List<Seat> selectedSeats){
        if (screening.bookSeats(selectedSeats)) {
            view.updateAvailableSeats(screening.getAvailableSeats());
            view.showSuccess("Seats booked successfully.");
            return true;
        } else {
            view.showError("Booking failed. Please try again.");
            return false;
        }
    }
}
