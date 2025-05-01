package ch.zhaw.it.pm2.omnicinema.observer;

import ch.zhaw.it.pm2.omnicinema.model.Seat;
import ch.zhaw.it.pm2.omnicinema.ui.LandingPageGUI;

import java.util.List;

public class SeatObserver implements Observer<List<Seat>> {
    private final LandingPageGUI view;

    public SeatObserver(LandingPageGUI view) {
        this.view = view;
    }

    @Override
    public void update(List<Seat> oldSeats, List<Seat> newSeats) {
        if (newSeats.isEmpty()) {
            view.showNoResultsFound(); // Or a specific method for no seats available
        } else {
            view.displaySeats(newSeats); // Ensure `LandingPageGUI` has this method
        }
    }
}