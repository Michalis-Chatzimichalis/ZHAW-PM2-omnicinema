package ch.zhaw.it.pm2.omnicinema.ui;

import ch.zhaw.it.pm2.omnicinema.model.*;
import ch.zhaw.it.pm2.omnicinema.observer.ScreeningObservable;
import ch.zhaw.it.pm2.omnicinema.observer.ScreeningObserver;
import javafx.fxml.FXML;
import javafx.geometry.Bounds;
import javafx.geometry.Side;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.stage.Popup;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class LandingPageGUI  {
    private final ScreeningObservable observable = new ScreeningObservable();
    private final List<CheckBox> genreCheckBoxes = new ArrayList<>();
    private Popup genrePopup;
    @FXML private GridPane filmGrid;
    @FXML private int filmCount = 0;
    @FXML private Button applyFiltersButton;
    @FXML private Button resetButton;
    @FXML private ComboBox<String> genreComboBox;
    @FXML private ComboBox<Language> languageFilter;
    @FXML private ComboBox<Location> locationFilter;
    @FXML private ComboBox<AgeRestriction> ageRestrictionFilter;
    @FXML private DatePicker dateFilter;
    @FXML private ListView<CheckBox> genreListView;


    public ScreeningObservable getObservable() {
        return observable;
    }

    /**
     * Initializes the GUI and sets up the observer pattern.
     */
    @FXML
    public void initialize() {
        observable.addObserver(new ScreeningObserver(this));
        initializeDatePicker();
        initializeGenreMultiSelect();
    }

    //helper method to initialize the date picker and grey out past dates
    private void initializeDatePicker() {
        dateFilter.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                if (date.isBefore(LocalDate.now())) {
                    setDisable(true);
                    setStyle("-fx-background-color: #d3d3d3;");
                }
            }
        });
    }

    private void initializeGenreMultiSelect() {
        VBox checkboxContainer = new VBox(5);
        checkboxContainer.setStyle("-fx-padding: 10; -fx-background-color: white; -fx-border-color: gray;");

        for (Genre genre : Genre.values()) {
            CheckBox checkBox = new CheckBox(genre.name());
            checkBox.setUserData(genre);
            genreCheckBoxes.add(checkBox);
            checkboxContainer.getChildren().add(checkBox);

            checkBox.selectedProperty().addListener((obs, oldVal, newVal) -> updateGenreComboBoxText());
        }

        genrePopup = new Popup();
        genrePopup.setAutoHide(true);
        genrePopup.getContent().add(checkboxContainer);

        genreComboBox.setEditable(false);
        genreComboBox.setPromptText("Select genre(s)");
        genreComboBox.setOnMouseClicked(event -> {
            if (!genrePopup.isShowing()) {
                Bounds bounds = genreComboBox.localToScreen(genreComboBox.getBoundsInLocal());
                genrePopup.show(genreComboBox, bounds.getMinX(), bounds.getMaxY());
            } else {
                genrePopup.hide();
            }
            event.consume();
        });

        updateGenreComboBoxText();
    }

    private void updateGenreComboBoxText() {
        List<String> selected = genreCheckBoxes.stream()
                .filter(CheckBox::isSelected)
                .map(CheckBox::getText)
                .toList();

        genreComboBox.setValue(
                selected.isEmpty() ? "" :
                        selected.size() == 1 ? selected.getFirst() : "Multiple genres"
        );
    }

    /**
     * Displays the screenings in the grid.
     * @param screenings the list of screenings to display
     */
    public void displayScreenings(List<Screening> screenings) {
        filmGrid.getChildren().clear();
        filmCount = 0;
        List<Film> displayed = new ArrayList<>();
        for (Screening screening : screenings) {
            Film film = screening.getFilm();
            if (!displayed.contains(film)) {
                addFilm(film);
                displayed.add(film);
            }
        }
    }

    /**
     * Adds a film to the grid.
     * @param film the film to add
    */
    public void addFilm(Film film) {
        int row = filmCount / 2;
        int col = filmCount % 2;

        // Erstellen der Film-Box
        HBox filmBox = new HBox(15);
        filmBox.setAlignment(Pos.CENTER_LEFT);
        filmBox.setStyle("-fx-cursor: hand;"); // Cursor zeigt, dass klickbar

        Region region = new Region();
        region.setPrefSize(80, 120);
        region.setStyle("-fx-background-color: lightgray;");

        VBox filmDetails = new VBox(5);
        filmDetails.setAlignment(Pos.CENTER_LEFT);
        Label titleLabel = new Label(film.title());
        titleLabel.setStyle("-fx-font-weight: bold;");
        Label durationLabel = new Label(film.duration() + " Min.");
        Label languageLabel = new Label(film.language().name());

        filmDetails.getChildren().addAll(titleLabel, durationLabel, languageLabel);
        filmBox.getChildren().addAll(region, filmDetails);

        // Nur Klick-Ereignis
        filmBox.setOnMouseClicked(event -> {
            System.out.println("Film geklickt: " + film.title());
        });

        // Zur GridPane hinzufügen
        filmGrid.add(filmBox, col, row);
        filmCount++;
    }

    public void showNoResultsFound() {
        filmGrid.getChildren().clear();
        filmCount = 0;
        filmGrid.add(new Label("No movies found."), 0, 0);
    }

    /**
     * Sets the filter handlers for the apply and reset buttons.
     * @param onApply the action to perform when the apply button is clicked
     * @param onReset the action to perform when the reset button is clicked
     */
    public void setFilterHandlers(Runnable onApply, Runnable onReset) {
        applyFiltersButton.setOnAction(e -> onApply.run());
        resetButton.setOnAction(e -> {
            resetFilterFields();
            onReset.run();
        });
    }

    /**
     * Gets the selected filter values.
     * @return the selected filter values
     */
    //public Genre getSelectedGenre() { return genreFilter.getValue(); }
    public List<Genre> getSelectedGenre() {
        return genreCheckBoxes.stream()
                .filter(CheckBox::isSelected)
                .map(cb -> Genre.valueOf(cb.getText()))
                .toList();
    }
    public Language getSelectedLanguage() { return languageFilter.getValue(); }
    public Location getSelectedLocation() { return locationFilter.getValue(); }
    public AgeRestriction getSelectedAgeRestriction() { return ageRestrictionFilter.getValue(); }
    public LocalDate getSelectedDate() { return dateFilter.getValue(); }

    /**
     * Resets all filter fields to their default state.
     */
    public void resetFilterFields() {
        genreCheckBoxes.forEach(cb -> cb.setSelected(false));
        updateGenreComboBoxText();
        languageFilter.setValue(null);
        locationFilter.setValue(null);
        ageRestrictionFilter.setValue(null);
        dateFilter.setValue(null);
    }

    /**
     * Notifies observers about a screening update.
     * @param oldList the old list of screenings
     * @param newList the new list of screenings
     */
    public void notifyScreeningUpdate(List<Screening> oldList, List<Screening> newList) {
        observable.notifyObservers(oldList, newList);
    }
}
