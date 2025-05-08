package ch.zhaw.it.pm2.omnicinema.observer;

import ch.zhaw.it.pm2.omnicinema.model.Seat;
import ch.zhaw.it.pm2.omnicinema.ui.BookingViewGUI;
import ch.zhaw.it.pm2.omnicinema.ui.LandingPageGUI;

import java.util.List;

public class SeatObserver implements Observer<List<Seat>> {
    private final BookingViewGUI view;

    public SeatObserver(BookingViewGUI view) {
        this.view = view;
    }

    /**
     * This method is called when the observable notifies its observers of a change.
     * It updates the view with the new list of available seats.
     *
     * @param oldSeats the previous list of seats
     * @param newSeats the updated list of seats
     */
    @Override
    public void update(List<Seat> oldSeats, List<Seat> newSeats) {
        view.updateAvailableSeats(newSeats);
    }
}