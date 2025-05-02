package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.Screening;
import ch.zhaw.it.pm2.omnicinema.model.Seat;
import ch.zhaw.it.pm2.omnicinema.observer.SeatObservable;
import ch.zhaw.it.pm2.omnicinema.observer.SeatObserver;
import ch.zhaw.it.pm2.omnicinema.ui.BookingViewGUI;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BookingController {

    private ArrayList<Seat> oldSeats; // Initial state (before any booking)
    private BookingViewGUI view;
    private final Screening screening;
    private final SeatObservable seatObservable;

    public BookingController(Screening screening, SeatObservable seatObservable) {
        this.screening = screening;
        this.seatObservable = seatObservable;
        this.oldSeats = new ArrayList<>(screening.getAvailableSeats());
    }

    /**
     * wird dann im OmniCinemaApp aufgerufen
     * @return
     */
    public Scene loadView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ch/zhaw/it/pm2/omnicinema/ui/BookingViewGUI.fxml"));
            Parent root = loader.load();
            view = loader.getController();
            view.setController(this);
            seatObservable.addObserver(new SeatObserver(view));
            initializeSeats();
            return new Scene(root);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load BookingViewGUI.fxml", e);
        }
    }

    private void initializeSeats() {
        view.drawSeats(screening.getAvailableSeats());
    }

    /**
     * Selects the seats for booking. Notifies observers about the change.
     * @param selectedSeats
     */
    public void selectSeats(List<Seat> selectedSeats) {
        if (screening.selectSeats(selectedSeats)) {
            notifySeatUpdate();
        } else {
            view.showError("Some selected seats are not available.");
        }
    }

    /**
     * Books the selected seats. Notifies observers about the change.
     * @param selectedSeats
     * @return true if booking is successful, false otherwise
     */
    public boolean bookSeats(List<Seat> selectedSeats) {
        if (screening.bookSeats(selectedSeats)) {
            notifySeatUpdate();
            view.showSuccess("Seats booked successfully ✅");
            return true;
        } else {
            view.showError("Booking failed. Please try again ❌");
            return false;
        }
    }

    private void notifySeatUpdate() {
        List<Seat> newSeats = screening.getAvailableSeats();  // New state (after booking)
        seatObservable.notifyObservers(oldSeats, newSeats);  // Notify observers with both states
        oldSeats = new ArrayList<>(newSeats);         // Update oldSeats to the new state after notification
    }
}
