package ch.zhaw.it.pm2.omnicinema.model;

import java.util.List;

public class SeatObservable {

    public void addObserver(SeatObserver seatObserver) {
        // Implementation for adding an observer to the seat observable
        // This could involve adding the observer to a list of observers
    }

    public void removeObserver(SeatObserver seatObserver) {
        // Implementation for removing an observer from the seat observable
        // This could involve removing the observer from the list of observers
    }

    public void notifyObserver(List<Seat> oldAvailableSeats, List<Seat> newAvailableSeats) {
        // Implementation for notifying all observers of a change in the seat
        // This could involve iterating through the list of observers and calling a method on each
    }
}
