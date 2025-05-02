package ch.zhaw.it.pm2.omnicinema.ui;

import ch.zhaw.it.pm2.omnicinema.controller.BookingController;
import ch.zhaw.it.pm2.omnicinema.model.Seat;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

import java.util.*;

public class BookingViewGUI {

    @FXML
    private GridPane seatGrid;

    @FXML
    private Label selectedCountLabel;

    private BookingController controller;
    private final Map<Button, Seat> seatButtonMap = new HashMap<>();
    private final List<Seat> selectedSeats = new ArrayList<>();

    public void setController(BookingController controller) {
        this.controller = controller;
    }

    /**
     * Draws the seats on the grid.
     * Details:
     *  - A new button is created for every seat.
     *  - if the seat is available, the button is clickable and has a green background.
     *  - if the seat is not available, the button is disabled and has a grey background.
     *  - Buttons are positioned in the grid using seat number and row letter.
     * @param seats the list of seats to be displayed
     */
    public void drawSeats(List<Seat> seats) {
        seatGrid.getChildren().clear();
        seatButtonMap.clear();
        selectedSeats.clear();

        for (Seat seat : seats) {
            Button btn = new Button();
            btn.setPrefSize(30, 30);

            if (seat.isAvailable()) {
                btn.setStyle("-fx-background-color: #8BC34A;");
                btn.setOnAction(e -> handleSeatToggle(btn, seat));
            } else {
                btn.setStyle("-fx-background-color: #BDBDBD;");
                btn.setDisable(true);
            }

            seatGrid.add(btn, seat.getSeatNumber() - 1, seat.getRow() - 'A');
            seatButtonMap.put(btn, seat);
        }

        updateSelectedLabel();
    }

    private void handleSeatToggle(Button btn, Seat seat) {
        if (selectedSeats.contains(seat)) {
            selectedSeats.remove(seat);
            btn.setStyle("-fx-background-color: #8BC34A;");
        } else {
            selectedSeats.add(seat);
            btn.setStyle("-fx-background-color: #2196F3;");
        }
        controller.selectSeats(selectedSeats);
        updateSelectedLabel();
    }

    @FXML
    private void handleBookSeats() {
        if (controller.bookSeats(selectedSeats)) {
            selectedSeats.clear();
        }
        updateSelectedLabel();
    }

    private void updateSelectedLabel() {
        selectedCountLabel.setText("Selected Seats: " + selectedSeats.size());
    }

    /**
     * Shows an error message in a dialog.
     * @param message the error message to be displayed from BookingController
     */
    public void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Booking Error");
        alert.setHeaderText("Could not complete booking");
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Shows a success message in a dialog.
     * @param message the success message to be displayed from BookingController
     */
    public void showSuccess(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Booking Successful");
        alert.setHeaderText("Seats Booked");
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Updates the available seats in the view.
     * Is called by the SeatObserver when the seat availability changes.
     * @param newSeats the new list of available seats
     */
    public void updateAvailableSeats(List<Seat> newSeats) {
        drawSeats(newSeats);
    }
}
