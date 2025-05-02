package ch.zhaw.it.pm2.omnicinema.ui;

import ch.zhaw.it.pm2.omnicinema.model.Film;
import ch.zhaw.it.pm2.omnicinema.model.Screening;
import javafx.fxml.FXML;
import javafx.scene.layout.GridPane;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;

import java.util.List;


public class LandingPageGUI  {
    @FXML
    private GridPane filmGrid;
    private int filmCount = 0;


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

        filmBox.setOnMouseClicked(event -> {
            System.out.println("Film geklickt: " + film.title());
        });

        filmGrid.add(filmBox, col, row);
        filmCount++;
    }

    public void showNoResultsFound() {
        filmGrid.getChildren().clear();
        filmCount = 0;

        Label noResults = new Label("No movies found.");
        filmGrid.add(noResults, 0, 0);
    }


    public void displayScreenings(List<Screening> currentFilteredScreenings) {
    }
}
