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

    @Override
    public void update(List<Seat> oldSeats, List<Seat> newSeats) {
        view.updateAvailableSeats(newSeats);
    }
}