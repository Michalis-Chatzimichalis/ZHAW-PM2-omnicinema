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

    public void setNavigationManager(NavigationManager navManager) {
        this.navManager = navManager;
    }

    public void setScreening(Screening screening) {
        this.currentScreening = screening;
        if (screening != null && screening.getCinemaHall() != null) {
            drawSeats(screening.getCinemaHall().getSeats());
        }
    }

    public void updateSelectedLabel(int selectedSeatsCount) {
        selectedCountLabel.setText("Selected Seats: " + selectedSeatsCount);
    }

    public void updateSeatButtonStyle(Button btn, Seat seat, boolean isSelected) {
        if (isSelected) {
            btn.setStyle("-fx-background-color: #2196F3;");
        } else {
            btn.setStyle("-fx-background-color: #8BC34A;");
        }
    }

    /*public void drawSeats(List<Seat> seats) {
        seatGrid.getChildren().clear();
        seatButtonMap.clear();

        for (Seat seat : seats) {
            Button btn = new Button();
            btn.setPrefSize(30, 30);

            if (seat.isAvailable()) {
                btn.setStyle("-fx-background-color: #8BC34A;");
            } else {
                btn.setStyle("-fx-background-color: #BDBDBD;");
                btn.setDisable(true);
            }

            seatGrid.add(btn, seat.getSeatNumber() - 1, seat.getRow() - 'A');
            seatButtonMap.put(btn, seat);
        }

        updateSelectedLabel(0); // Always start at 0
    }*/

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

        // Determine max seats in any row (for centering)
        int maxSeatsInRow = seatsByRow.values().stream()
                .mapToInt(List::size)
                .max()
                .orElse(0);

        int rowIndex = 0;
        for (Map.Entry<Character, List<Seat>> entry : seatsByRow.entrySet()) {
            List<Seat> rowSeats = entry.getValue();
            rowSeats.sort(Comparator.comparingInt(Seat::getSeatNumber));

            // Add row label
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

    public void bookSeats() {
        bookSeatsButton.setDisable(true);
        drawSeats(Collections.emptyList());
    }

    public Button getBookSeatsButton() {
        return bookSeatsButton;
    }

    public Button getSeatButton(Seat seat) {
        return seatButtonMap.entrySet().stream()
                .filter(entry -> entry.getValue().equals(seat))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
    }

    public Map<Button, Seat> getSeatButtonMap() {
        return seatButtonMap;
    }

    public void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Booking Error");
        alert.setHeaderText(message);
        alert.showAndWait();
    }

    public void showSuccess(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Booking Successful");
        alert.setHeaderText(message);
        alert.showAndWait();
    }

    public void updateAvailableSeats(List<Seat> newSeats) {
        drawSeats(newSeats);
    }
}
