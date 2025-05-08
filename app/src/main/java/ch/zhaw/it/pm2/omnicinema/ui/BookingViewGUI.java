package ch.zhaw.it.pm2.omnicinema.ui;

import ch.zhaw.it.pm2.omnicinema.NavigationManager;
import ch.zhaw.it.pm2.omnicinema.model.Screening;
import ch.zhaw.it.pm2.omnicinema.model.Seat;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

import java.io.IOException;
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
    private NavigationManager navManager;
    private Screening currentScreening;

    /**
     * Initializes the BookingViewGUI.
     * This method sets up the action listeners for the buttons.
     */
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
                try {
                    navManager.navigateTo(NavigationManager.NavigationTarget.LANDING_PAGE, null);
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        });
    }

    /**
     * Sets the NavigationManager for this view.
     * This method is called to enable navigation from this view.
     *
     * @param navManager The NavigationManager instance to be set
     */
    public void setNavigationManager(NavigationManager navManager) {
        this.navManager = navManager;
    }

    /**
     * Sets the current screening and draws the seats for that screening.
     * This method is called when a new screening is selected.
     *
     * @param screening The Screening object containing the seat information
     */
    public void setScreening(Screening screening) {
        this.currentScreening = screening;
        if (screening != null && screening.getCinemaHall() != null) {
            drawSeats(screening.getCinemaHall().getSeats());
        }
    }

    /**
     * Updates the label displaying the number of selected seats.
     * This method is called whenever the selection changes.
     *
     * @param selectedSeatsCount The number of currently selected seats
     */
    public void updateSelectedLabel(int selectedSeatsCount) {
        selectedCountLabel.setText("Selected Seats: " + selectedSeatsCount);
    }

    /**
     * Updates the style of the seat button based on its selection state.
     * This method is called when a seat is selected or deselected.
     *
     * @param btn The button representing the seat
     * @param seat The Seat object associated with the button
     * @param isSelected True if the seat is selected, false otherwise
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
     * Seats are grouped by row and sorted by seat number within each row.
     * The layout is centered based on the maximum number of seats in any row.
     *
     * @param seats List of Seat objects to be displayed
     */
    public void drawSeats(List<Seat> seats) {
        seatGrid.getChildren().clear();
        seatButtonMap.clear();

        Map<Character, List<Seat>> seatsByRow = new TreeMap<>();
        for (Seat seat : seats) {
            seatsByRow.computeIfAbsent(seat.getRow(), k -> new ArrayList<>()).add(seat);
        }

        int maxSeatsInRow = seatsByRow.values().stream()
                .mapToInt(List::size)
                .max()
                .orElse(0);

        int rowIndex = 0;
        for (Map.Entry<Character, List<Seat>> entry : seatsByRow.entrySet()) {
            List<Seat> rowSeats = entry.getValue();
            rowSeats.sort(Comparator.comparingInt(Seat::getSeatNumber));

            seatGrid.add(createRowLabel(entry.getKey()), 0, rowIndex);

            int offset = (maxSeatsInRow - rowSeats.size()) / 2;

            for (int i = 0; i < rowSeats.size(); i++) {
                Seat seat = rowSeats.get(i);
                Button seatButton = createSeatButton(seat);
                seatGrid.add(seatButton, i + offset + 1, rowIndex);
                seatButtonMap.put(seatButton, seat);
            }

            rowIndex++;
        }

        updateSelectedLabel(0);
        bookSeatsButton.setDisable(true);
    }

    private Label createRowLabel(char rowChar) {
        Label label = new Label(String.valueOf(rowChar));
        label.setStyle("-fx-font-weight: bold;");
        return label;
    }

    private Button createSeatButton(Seat seat) {
        Button btn = new Button();
        btn.setPrefSize(30, 30);
        if (seat.isAvailable()) {
            btn.setStyle("-fx-background-color: #8BC34A;");
        } else {
            btn.setStyle("-fx-background-color: #BDBDBD;");
            btn.setDisable(true);
        }
        return btn;
    }

    /**
     * Sets up the action for the seat buttons.
     * When a seat button is clicked, it toggles the selection state of the seat.
     */
    public void bookSeats() {
        bookSeatsButton.setDisable(true);
        drawSeats(Collections.emptyList());
    }

    public Button getBookSeatsButton() {
        return bookSeatsButton;
    }

    /**
     * Returns the button associated with a given seat.
     *
     * @param seat The Seat object for which to find the button
     * @return Button associated with the seat, or null if not found
     */
    public Button getSeatButton(Seat seat) {
        return seatButtonMap.entrySet().stream()
                .filter(entry -> entry.getValue().equals(seat))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }

    /**
     * Returns the map of seat buttons to their corresponding Seat objects.
     *
     * @return Map of Button to Seat
     */
    public Map<Button, Seat> getSeatButtonMap() {
        return seatButtonMap;
    }

    /**
     * Displays an error message to the user.
     *
     * @param message The message to be displayed
     */
    public void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Booking Error");
        alert.setHeaderText(message);
        alert.showAndWait();
    }

    /**
     * Displays a success message to the user.
     *
     * @param message The message to be displayed
     */
    public void showSuccess(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Booking Successful");
        alert.setHeaderText(message);
        alert.showAndWait();
    }

    /**
     * Updates the available seats in the view.
     * This method is called from the observer, when the seat availability changes.
     *
     * @param newSeats The updated list of available seats
     */
    public void updateAvailableSeats(List<Seat> newSeats) {
        drawSeats(newSeats);
    }
}