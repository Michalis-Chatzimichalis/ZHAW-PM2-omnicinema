package ch.zhaw.it.pm2.omnicinema.ui;

import ch.zhaw.it.pm2.omnicinema.controller.BookingController;
import ch.zhaw.it.pm2.omnicinema.model.Screening;
import ch.zhaw.it.pm2.omnicinema.model.Seat;
import javafx.fxml.FXML;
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
    private Map<Button, Seat> seatButtonMap = new HashMap<>();
    private List<Seat> selectedSeats = new ArrayList<>();

    public void initializeWith(Screening screening) {
        this.controller = new BookingController(this, screening);
        drawSeats(screening.getAvailableSeats());
    }

    private void drawSeats(List<Seat> seats) {
        seatGrid.getChildren().clear();
        seatButtonMap.clear();
        selectedSeats.clear();

        // Determine maxRow and maxCol from the CinemaHall's seat list
        char maxRow = seats.stream().map(Seat::getRow).max(Character::compareTo).orElse('A');
        int maxCol = seats.stream().mapToInt(Seat::getSeatNumber).max().orElse(20);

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

    public void updateAvailableSeats(List<Seat> newSeats) {
        drawSeats(newSeats);
    }

    public void showError(String message) {
        // Ideally use a dialog or label — keeping it simple here:
        System.err.println("ERROR: " + message);
    }

    public void showSuccess(String message) {
        System.out.println("SUCCESS: " + message);
    }

    private void updateSelectedLabel() {
        selectedCountLabel.setText("Selected Seats: " + selectedSeats.size());
    }
}

