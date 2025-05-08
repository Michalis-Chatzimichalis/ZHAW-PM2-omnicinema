package ch.zhaw.it.pm2.omnicinema.ui;

import ch.zhaw.it.pm2.omnicinema.NavigationManager;
import ch.zhaw.it.pm2.omnicinema.model.Screening;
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
    @FXML
    private Button bookSeatsButton;
    @FXML
    private Button backButton;
    @FXML
    private Button homeButton;

    private final Map<Button, Seat> seatButtonMap = new HashMap<>();
    private final List<Seat> selectedSeats = new ArrayList<>();

    private NavigationManager navManager;
    private Screening currentScreening;

    public void initialize() {
        backButton.setOnAction(e -> {
            if (navManager != null && currentScreening != null) {
                try {
                    navManager.navigateTo(NavigationManager.NavigationTarget.FILM_DETAILS, currentScreening.getFilm());
                } catch (Exception ex) {
                    showError("Navigation to Film Details failed.");
                }
            }
        });

        homeButton.setOnAction(e -> {
            if (navManager != null) {
                navManager.navigateToLandingPage();
            }
        });
    }

    /**
     * Sets the NavigationManager for this GUI.
     * This allows navigation to different views within the application.
     *
     * @param navManager the NavigationManager instance
     */
    public void setNavigationManager(NavigationManager navManager) {
        this.navManager = navManager;
    }

    public void setScreening(Screening screening) {
        this.currentScreening = screening;
    }

    // Exposed method to update selected seats count label
    /**
     * Updates the label showing the number of selected seats.
     * @param selectedSeatsCount the count of selected seats
     */
    public void updateSelectedLabel(int selectedSeatsCount) {
        selectedCountLabel.setText("Selected Seats: " + selectedSeatsCount);
    }

    /**
     * Updates the style of the seat button based on its selection status.
     * @param btn the button representing the seat
     * @param seat the seat object
     * @param isSelected true if the seat is selected, false otherwise
     */
    public void updateSeatButtonStyle(Button btn, Seat seat, boolean isSelected) {
        if (isSelected) {
            btn.setStyle("-fx-background-color: #2196F3;");
        } else {
            btn.setStyle("-fx-background-color: #8BC34A;");
        }
    }

    /**
     * Draws the seats in the grid pane.
     * @param seats the list of seats to be displayed
     */
    public void drawSeats(List<Seat> seats) {
        seatGrid.getChildren().clear();
        seatButtonMap.clear();

        for (Seat seat : seats) {
            Button btn = new Button();
            btn.setPrefSize(30, 30);

            if (seat.isAvailable()) {
                btn.setStyle("-fx-background-color: #8BC34A;");
                // Pass the seat to the controller for action handling
                // The controller handles the seat toggle
                // We just inform the controller that the button was clicked
                // The controller will update the seat status and notify observers
                btn.setOnAction(e -> {
                    handleSeatClick(seat);
                });
            } else {
                btn.setStyle("-fx-background-color: #BDBDBD;");
                btn.setDisable(true);
            }
            seatGrid.add(btn, seat.getSeatNumber() - 1, seat.getRow() - 'A');
            seatButtonMap.put(btn, seat);
        }
        updateSelectedLabel(selectedSeats.size());
    }

    /** Exposed method for handling seat toggle, but logic will be in the controller
     * This is now handled by the controller, we just pass the seat to it
     * The controller will update the selected seats and UI accordingly
     */
    private void handleSeatClick(Seat seat) {

    }

    /**
     * Book the selected seats and clear the selection.
     * This method is called when the user confirms the booking.
     */

    public void bookSeats() {
        bookSeatsButton.setDisable(true);
        drawSeats(Collections.emptyList());
    }

    /**
     * Gets the button associated with a seat.
     * @param seat the seat object
     * @return the button associated with the seat, or null if not found
     */
    public Button getSeatButton(Seat seat) {
        // Find the button in the map and return it
        return seatButtonMap.entrySet().stream()
                .filter(entry -> entry.getValue().equals(seat))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }

    /**
     * Show error dialog
     * @param message the error message to display
     */
    public void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Booking Error");
        alert.setHeaderText("Could not complete booking");
        alert.setContentText(message);
        alert.showAndWait();
    }

    // Show success dialog
    public void showSuccess(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Booking Successful");
        alert.setHeaderText("Seats Booked");
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Update the available seats in the view.
     * This method is called by observers when the available seats change.
     * @param newSeats the new list of available seats
     */
    public void updateAvailableSeats(List<Seat> newSeats) {
        drawSeats(newSeats);
    }
}
