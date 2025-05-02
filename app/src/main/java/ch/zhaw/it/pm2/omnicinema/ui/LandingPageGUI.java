package ch.zhaw.it.pm2.omnicinema.ui;

import ch.zhaw.it.pm2.omnicinema.controller.LandingPageController;
import ch.zhaw.it.pm2.omnicinema.model.*;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class LandingPageGUI  {
    private LandingPageController controller;
    @FXML
    private GridPane filmGrid;
    private int filmCount = 0;

    @FXML
    private Button applyFiltersButton;

    @FXML
    private Button resetButton;

    @FXML private ComboBox<Genre> genreFilter;
    @FXML private ComboBox<Language> languageFilter;
    @FXML private ComboBox<Location> locationFilter;
    @FXML private ComboBox<AgeRestriction> ageRestrictionFilter;
    @FXML private DatePicker dateFilter;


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

        Label noResults = new Label("No movies found.");
        filmGrid.add(noResults, 0, 0);
    }

    /*
    public void displayScreenings(List<Screening> currentFilteredScreenings) {
    }


    @FXML
    public void initialize(Cinema cinema) {
        this.controller = new LandingPageController(cinema,this);
        //applyFiltersButton.setOnAction(event -> controller.applyFilters());
        resetButton.setOnAction(event -> controller.resetFilters());
    }
     */
    @FXML
    public void initialize(Cinema cinema) {
        this.controller = new LandingPageController(cinema, this);

        applyFiltersButton.setOnAction(event -> {
            Genre selectedGenre = genreFilter.getValue();
            Language selectedLanguage = languageFilter.getValue();
            Location selectedLocation = locationFilter.getValue();
            AgeRestriction selectedAgeRestriction = ageRestrictionFilter.getValue();
            LocalDate selectedDate = dateFilter.getValue();

            List<Genre> genres = selectedGenre != null ? List.of(selectedGenre) : List.of();

            controller.filterScreenings(
                    null, // Film wird nicht direkt gefiltert
                    selectedLocation,
                    genres,
                    selectedDate,
                    selectedAgeRestriction,
                    selectedLanguage
            );
        });

        resetButton.setOnAction(event -> controller.resetFilters());
    }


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
}
