package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.Screening;
import ch.zhaw.it.pm2.omnicinema.model.Seat;
import ch.zhaw.it.pm2.omnicinema.ui.BookingViewGUI;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.IOException;
import java.util.List;

public class BookingController {

    private BookingViewGUI view;
    private Screening screening;
    private Scene bookingScene;

    public BookingController(Screening screening) {
        this.screening = screening;
        loadView();
        initializeSeats();
    }

    private void loadView() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/booking_view.fxml"));
            Parent root = loader.load();
            view = loader.getController();
            view.setController(this);  // Inject this controller
            bookingScene = new Scene(root);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load BookingViewFXML", e);
        }
    }

    public Scene showBookingView() {
        return bookingScene;
    }

    private void initializeSeats() {
        view.drawSeats(screening.getAvailableSeats());
    }

    public void selectSeats(List<Seat> selectedSeats) {
        if (screening.selectSeats(selectedSeats)) {
            view.updateAvailableSeats(screening.getAvailableSeats());
        } else {
            view.showError("Some selected seats are not available.");
        }
    }

    public boolean bookSeats(List<Seat> selectedSeats) {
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
