package ch.zhaw.it.pm2.omnicinema.ui;

import ch.zhaw.it.pm2.omnicinema.model.AgeRestriction;
import ch.zhaw.it.pm2.omnicinema.model.Film;
import ch.zhaw.it.pm2.omnicinema.model.Genre;
import ch.zhaw.it.pm2.omnicinema.model.Language;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

import java.io.File;
import java.util.List;

public class FilmDetailsGUI {

    private final Film film;

    public FilmDetailsGUI(Film film) {
        this.film = film;
    }

    private TextFlow createBoldLabel(String label, String value) {
        Text boldText = new Text(label);
        boldText.setStyle("-fx-font-weight: bold;");
        Text normalText = new Text(value);
        return new TextFlow(boldText, normalText);
    }

    public Scene viewFilmDetails() {
        // Image from resources folder
        String directoryPath = "src/main/java/resources/img/";
        File file = new File(directoryPath + film.posterImage());
        String posterImage = file.toURI().toString();

        // Sample data
        String title = film.title();
        Language language = film.language();
        List<Genre> genres = film.genres();
        AgeRestriction ageRestriction = film.ageRestriction();
        String description = film.description();
        int duration = film.duration();

        Button homeButton = new Button("Home");
        Button allScreeningsButton = new Button("All Screenings");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox bottomBar = new HBox(10, homeButton, spacer, allScreeningsButton);
        bottomBar.setPadding(new Insets(10));

        // Poster
        ImageView posterView = new ImageView();
        try {
            Image image = new Image(posterImage);
            posterView.setImage(image);
            posterView.setFitHeight(300);
            posterView.setPreserveRatio(true);
        } catch (Exception e) {
            System.out.println("Image not found: " + e.getMessage());
        }

        // Movie details
        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-font-weight: bold;");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: #333;");
        TextFlow langFlow = createBoldLabel("Language: ", language.toString());
        TextFlow genreFlow = createBoldLabel("Genres: ", String.join(", ", genres.stream().map(Enum::name).toList()));
        TextFlow ageFlow = createBoldLabel("Age Restriction: ", ageRestriction.toString());
        TextFlow durationFlow = createBoldLabel("Duration: ", duration + " min");
        TextFlow descFlow = createBoldLabel("Description: ", description);
        VBox detailsBox = new VBox(10, titleLabel, langFlow, genreFlow, ageFlow, durationFlow, descFlow);
        detailsBox.setPadding(new Insets(10));

        // Horizontal layout for poster and details
        HBox contentBox = new HBox(20, posterView, detailsBox);
        contentBox.setPadding(new Insets(10));

        // Root layout
        BorderPane root = new BorderPane();
        root.setCenter(contentBox);
        root.setBottom(bottomBar);
        return new Scene(root, 800, 400);
    }
}