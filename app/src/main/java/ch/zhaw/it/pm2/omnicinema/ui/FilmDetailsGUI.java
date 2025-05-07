package ch.zhaw.it.pm2.omnicinema.ui;

import ch.zhaw.it.pm2.omnicinema.NavigationManager;
import ch.zhaw.it.pm2.omnicinema.model.*;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

import java.awt.event.MouseEvent;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class FilmDetailsGUI {

    private static final String SCREENING_STYLE = "-fx-background-color: #e8e8e8; -fx-padding: 10;";
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private final Film film;

    @FXML
    private HBox contentBox;
    @FXML
    private Accordion accordion;
    @FXML
    private HBox bottomBar;

    private NavigationManager navManager;

    public FilmDetailsGUI(Film film) {
        this.film = film;
    }

    public Scene viewFilmDetails(List<Cinema> allCinemas) {
        BorderPane root = new BorderPane();
        ImageView imageView = createPosterImageView();
        VBox detailsBox = createFilmDetailsBox();
        contentBox = new HBox(20, imageView, detailsBox);
        contentBox.setPadding(new Insets(10));

        bottomBar = createBottomBar();
        accordion = createScreeningsAccordion(allCinemas);

        root.setCenter(contentBox);
        root.setBottom(bottomBar);
        root.setRight(accordion);

        return new Scene(root, 800, 400);
    }

    private ImageView createPosterImageView() {
        ImageView imageView = new ImageView(loadPosterImage(film.posterImage()));
        imageView.setFitHeight(300);
        imageView.setPreserveRatio(true);
        return imageView;
    }

    private VBox createFilmDetailsBox() {
        Label titleLabel = new Label(film.title());
        titleLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: #333; -fx-font-weight: bold;");

        TextFlow langFlow = createBoldLabel("Language: ", film.language().toString());
        TextFlow genreFlow = createBoldLabel("Genres: ", film.genres().stream().map(Enum::name).collect(Collectors.joining(", ")));
        TextFlow ageFlow = createBoldLabel("Age Restriction: ", film.ageRestriction().toString());
        TextFlow durationFlow = createBoldLabel("Duration: ", film.duration() + " min");
        TextFlow descFlow = createBoldLabel("Description: ", film.description());

        VBox detailsBox = new VBox(10, titleLabel, langFlow, genreFlow, ageFlow, durationFlow, descFlow);
        detailsBox.setPadding(new Insets(10));
        return detailsBox;
    }

    private HBox createBottomBar() {
        Button homeButton = new Button("Home");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox bar = new HBox(10, spacer, homeButton);
        bar.setPadding(new Insets(10));
        homeButton.setOnAction(e -> {
            navManager.navigateToLandingPage();
        });
        return bar;
    }

    private Accordion createScreeningsAccordion(List<Cinema> allCinemas) {
        Accordion rootAccordion = new Accordion();
        rootAccordion.setStyle("-fx-padding: 10 0 0 20; -fx-min-width: 200px");

        Map<String, List<Cinema>> cinemasByLocation = groupCinemasByLocation(allCinemas);

        for (Map.Entry<String, List<Cinema>> entry : cinemasByLocation.entrySet()) {
            TitledPane locationPane = createLocationPane(entry.getKey(), entry.getValue());
            if (locationPane != null) {
                rootAccordion.getPanes().add(locationPane);
            }
        }

        return rootAccordion;
    }

    private Map<String, List<Cinema>> groupCinemasByLocation(List<Cinema> cinemas) {
        Map<String, List<Cinema>> grouped = new HashMap<>();
        for (Cinema cinema : cinemas) {
            grouped.computeIfAbsent(cinema.getLocation(), k -> new ArrayList<>()).add(cinema);
        }
        return grouped;
    }

    private TitledPane createLocationPane(String location, List<Cinema> cinemasAtLocation) {
        Accordion locationAccordion = new Accordion();
        locationAccordion.setStyle("-fx-padding: 0 0 0 20");

        for (Cinema cinema : cinemasAtLocation) {
            TitledPane cinemaPane = createCinemaPane(cinema);
            if (cinemaPane != null) {
                locationAccordion.getPanes().add(cinemaPane);
            }
        }

        if (locationAccordion.getPanes().isEmpty()) return null;
        return new TitledPane(location, locationAccordion);
    }

    private TitledPane createCinemaPane(Cinema cinema) {
        List<Screening> screenings = cinema.findScreeningsByFilm(film);
        if (screenings.isEmpty()) return null;

        VBox screeningsBox = new VBox(10);
        for (Screening screening : screenings) {
            VBox screeningEntry = createScreeningBox(screening);

            screeningEntry.setOnMouseClicked(event -> {
                System.out.println("Clicked on screening at " +
                        cinema.getName() + " at " +
                        screening.getScreeningDate() + " " +
                        screening.getScreeningTime());
            });

            screeningsBox.getChildren().add(screeningEntry);
        }

        return new TitledPane(cinema.getName(), screeningsBox);
    }


    private VBox createScreeningBox(Screening screening) {
        VBox screeningEntry = new VBox(5);
        screeningEntry.setStyle(SCREENING_STYLE);

        screeningEntry.getChildren().addAll(
                createBoldLabel("Date: ", screening.getScreeningDate().format(DATE_FORMAT)),
                createBoldLabel("Time: ", screening.getScreeningTime().toString()),
                createBoldLabel("Hall: ", String.valueOf(screening.getCinemaHall().getHallId())),
                createBoldLabel("Available seats: ", String.valueOf(screening.getNrOfAvailableSeats()))
        );

        return screeningEntry;
    }


    private TextFlow createBoldLabel(String label, String value) {
        Text boldText = new Text(label);
        boldText.setStyle("-fx-font-weight: bold;");
        Text normalText = new Text(value);
        return new TextFlow(boldText, normalText);
    }

    private Image loadPosterImage(String imageName) {
        String resourcePath = "img/" + imageName;
        try {
            return new Image(Objects.requireNonNull(getClass().getClassLoader().getResource(resourcePath)).toExternalForm());
        } catch (Exception e) {
            System.err.println("Exception while loading image: " + imageName);
            e.printStackTrace();
            String fallback = "img/movie.jpg";
            return new Image(Objects.requireNonNull(getClass().getClassLoader().getResource(fallback)).toExternalForm());
        }
    }

    public void setNavigationManager(NavigationManager navManager) {
        this.navManager = navManager;
    }
}
