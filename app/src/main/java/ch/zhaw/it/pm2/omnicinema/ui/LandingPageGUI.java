package ch.zhaw.it.pm2.omnicinema.ui;

import ch.zhaw.it.pm2.omnicinema.NavigationManager;
import ch.zhaw.it.pm2.omnicinema.controller.LandingPageController;
import ch.zhaw.it.pm2.omnicinema.model.*;
import ch.zhaw.it.pm2.omnicinema.observer.*;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class LandingPageGUI {
    //private final Observable<List<Screening>> observable = new BaseObservable<>(){};
    private final List<CheckMenuItem> genreCheckItems = new ArrayList<>();
    @FXML
    private MenuButton genreMenuButton;
    @FXML
    private GridPane filmGrid;
    @FXML
    private int filmCount = 0;
    @FXML
    private Button applyFiltersButton;
    @FXML
    private Button resetButton;
    @FXML
    private ComboBox<Language> languageFilter;
    @FXML
    private ComboBox<Location> locationFilter;
    @FXML
    private ComboBox<AgeRestriction> ageRestrictionFilter;
    @FXML
    private DatePicker dateFilter;

    private NavigationManager navManager;

    private LandingPageController controller;


    /**
     * Initializes the GUI and sets up the observer pattern.
     */
    @FXML
    public void initialize() {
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

    public void setLandingPageController(LandingPageController controller) {
        this.controller = controller;
        controller.getObservable().addObserver((oldScreenings, newScreenings) -> {
            if (newScreenings.isEmpty()) {
                LandingPageGUI.this.showNoResultsFound();
            } else {
                LandingPageGUI.this.displayScreenings(newScreenings);
            }
        });

        setFilterHandlers(
                () -> controller.handleApplyFilters(
                        getSelectedGenre(),
                        getSelectedLanguage(),
                        getSelectedLocation(),
                        getSelectedAgeRestriction(),
                        getSelectedDate()
                ),
                () -> {
                    resetFilterFields();
                    controller.handleResetFilters();
                }
        );
        displayScreenings(controller.getCurrentFilteredScreenings());
    }

    /**
     * Initializes the genre filter using a MenuButton with CheckMenuItems for each Genre enum value.
     * Adds listeners to update the button's label dynamically based on the user's selection.
     */
    private void initializeGenreMultiSelect() {
        for (Genre genre : Genre.values()) {
            CheckMenuItem item = new CheckMenuItem(genre.name());
            item.setUserData(genre);
            genreCheckItems.add(item);
            genreMenuButton.getItems().add(item);

            item.selectedProperty().addListener((obs, oldVal, newVal) -> updateGenreMenuButtonText());
        }
        updateGenreMenuButtonText();
    }

    /**
     * Updates the MenuButton text based on the selected genre values.
     * If none are selected, it shows a default prompt. If one is selected, it shows its name.
     * If multiple are selected, it shows a summary label.
     */
    private void updateGenreMenuButtonText() {
        List<String> selected = genreCheckItems.stream()
                .filter(CheckMenuItem::isSelected)
                .map(MenuItem::getText)
                .toList();

        genreMenuButton.setText(
                selected.isEmpty() ? " " :
                        selected.size() == 1 ? selected.getFirst() : "Multiple Genres"
        );
    }

    /**
     * Displays the screenings in the grid.
     *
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
     *
     * @param film the film to add
     */
    public void addFilm(Film film) {
        int row = filmCount / 2;
        int col = filmCount % 2;

        HBox filmBox = createFilmBox(film);
        filmGrid.add(filmBox, col, row);
        filmCount++;
    }

    private HBox createFilmBox(Film film) {
        HBox filmBox = new HBox(15);
        filmBox.setAlignment(Pos.CENTER_LEFT);
        filmBox.setStyle("-fx-cursor: hand;");

        ImageView imageView = createImageView(film);
        VBox filmDetails = createFilmDetailsBox(film);

        filmBox.getChildren().addAll(imageView, filmDetails);

        filmBox.setOnMouseClicked(event -> {
            try {
                navManager.navigateTo(NavigationManager.NavigationTarget.FILM_DETAILS, film);
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        return filmBox;
    }

    private ImageView createImageView(Film film) {
        Image image = null;
        try {
            String resourcePath = "img/" + film.posterImage();
            URL url = getClass().getClassLoader().getResource(resourcePath);
            if (url != null) {
                image = new Image(url.toExternalForm());
            } else {
                throw new Exception("Poster not found");
            }
        } catch (Exception e) {
            System.err.println("Exception while loading image: " + film.posterImage());
            e.printStackTrace();
            String fallbackPath = "img/movie.jpg";
            image = new Image(Objects.requireNonNull(getClass().getClassLoader().getResource(fallbackPath)).toExternalForm());
        }

        ImageView imageView = new ImageView(image);
        imageView.setFitHeight(120);
        imageView.setPreserveRatio(true);
        return imageView;
    }

    private VBox createFilmDetailsBox(Film film) {
        VBox filmDetails = new VBox(5);
        filmDetails.setAlignment(Pos.CENTER_LEFT);

        Label titleLabel = new Label(film.title());
        titleLabel.setStyle("-fx-font-weight: bold;");

        Label durationLabel = new Label(film.duration() + " Min.");
        Label languageLabel = new Label(film.language().name());

        filmDetails.getChildren().addAll(titleLabel, durationLabel, languageLabel);
        return filmDetails;
    }


    public void showNoResultsFound() {
        filmGrid.getChildren().clear();
        filmCount = 0;
        filmGrid.add(new Label("No movies found."), 0, 0);
    }

    /**
     * Sets the filter handlers for the apply and reset buttons.
     *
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
     *
     * @return the selected filter values
     */
    private List<Genre> getSelectedGenre() {
        return genreCheckItems.stream()
                .filter(CheckMenuItem::isSelected)
                .map(item -> (Genre) item.getUserData())
                .toList();
    }

    /**
     * Gets the selected language from the filters.
     *
     * @return the selected filter values
     */
    private Language getSelectedLanguage() {
        return languageFilter.getValue();
    }

    /**
     * Gets the selected location from the filters.
     *
     * @return the selected filter values
     */
    private Location getSelectedLocation() {
        return locationFilter.getValue();
    }

    /**
     * Gets the selected age restriction from the filters.
     *
     * @return the selected filter values
     */
    private AgeRestriction getSelectedAgeRestriction() {
        return ageRestrictionFilter.getValue();
    }

    /**
     * Gets the selected date from the filters.
     *
     * @return the selected filter values
     */
    private LocalDate getSelectedDate() {
        return dateFilter.getValue();
    }

    /**
     * Resets all filter fields to their default state.
     */
    private void resetFilterFields() {
        genreCheckItems.forEach(item -> item.setSelected(false));
        updateGenreMenuButtonText();
        languageFilter.setValue(null);
        locationFilter.setValue(null);
        ageRestrictionFilter.setValue(null);
        dateFilter.setValue(null);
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
}
