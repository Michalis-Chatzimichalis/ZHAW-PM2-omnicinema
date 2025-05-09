package ch.zhaw.it.pm2.omnicinema.ui;

import ch.zhaw.it.pm2.omnicinema.NavigationManager;
import ch.zhaw.it.pm2.omnicinema.model.Cinema;
import ch.zhaw.it.pm2.omnicinema.model.Film;
import ch.zhaw.it.pm2.omnicinema.model.Screening;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.scene.text.TextFlow;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class FilmDetailsGUI {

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

    /**
     * This method creates the GUI for viewing film details.
     * It includes the film's poster, details, and screenings in different cinemas.
     *
     * @param allCinemas List of all cinemas to display screenings
     * @return Scene object containing the film details view
     */
    public Scene viewFilmDetails(List<Cinema> allCinemas) {
        BorderPane root = new BorderPane();
        ImageView imageView = createPosterImageView();
        VBox detailsBox = createFilmDetailsBox();
        contentBox = new HBox(10, imageView, detailsBox);
        contentBox.setPadding(new Insets(10));

        bottomBar = createBottomBar();
        accordion = createScreeningsAccordion(allCinemas);
        ScrollPane scrollPane = new ScrollPane(accordion);
        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);
        scrollPane.setPannable(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-padding: 10; -fx-background-color: transparent; -fx-border-color: transparent;");

        accordion.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");
        root.setCenter(contentBox);
        root.setBottom(bottomBar);
        root.setRight(scrollPane);

        return new Scene(root, 1100, 750);
    }

    private ImageView createPosterImageView() {
        ImageView imageView = new ImageView(loadPosterImage(film.posterImage()));
        imageView.setFitHeight(450);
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

        VBox detailsBox = new VBox(titleLabel, langFlow, genreFlow, ageFlow, durationFlow, descFlow);
        detailsBox.setPadding(new Insets(50));
        return detailsBox;
    }

    private HBox createBottomBar() {
        Button homeButton = new Button("Home");
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox bar = new HBox(10, spacer, homeButton);
        bar.setPadding(new Insets(10));
        homeButton.setOnAction(e -> {
            try {
                navManager.navigateTo(NavigationManager.NavigationTarget.LANDING_PAGE, null);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        return bar;
    }

    private Accordion createScreeningsAccordion(List<Cinema> allCinemas) {
        Accordion rootAccordion = new Accordion();
        rootAccordion.setStyle("-fx-padding: 10 0 0 20;");
        rootAccordion.setPrefWidth(250);

        Map<String, List<Cinema>> cinemasByLocation = groupCinemasByLocation(allCinemas);

        for (Map.Entry<String, List<Cinema>> entry : cinemasByLocation.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .collect(Collectors.toList())) {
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

        TitledPane locationPane = new TitledPane(location, locationAccordion);
        locationPane.setStyle("-fx-font-weight: bold;");

        boolean hasScreenings = false;

        for (Cinema cinema : cinemasAtLocation.stream()
                .sorted(Comparator.comparing(Cinema::getName))
                .toList()) {
            TitledPane cinemaPane = createCinemaPane(cinema);
            if (!cinemaPane.isDisable()) {
                hasScreenings = true;
            }
            locationAccordion.getPanes().add(cinemaPane);
        }

        if (!hasScreenings) {
            Label placeholder = new Label("No screenings available in this location.");
            VBox emptyBox = new VBox(placeholder);
            emptyBox.setPadding(new Insets(10));
            locationPane.setContent(emptyBox);
            locationPane.setText(location + " (No Screenings)");
            locationPane.setDisable(true);
        }

        return locationPane;
    }


    private TitledPane createCinemaPane(Cinema cinema) {
        List<Screening> screenings = cinema.findScreeningsByFilm(film).stream()
                .filter(s -> s.getNrOfAvailableSeats() > 0)
                .sorted(Comparator.comparing(Screening::getScreeningDate)
                        .thenComparing(Screening::getScreeningTime))
                .collect(Collectors.toList());
        VBox contentBox = new VBox(10);
        contentBox.setMaxWidth(Double.MAX_VALUE);

        TitledPane pane = new TitledPane(cinema.getName(), contentBox);

        if (screenings.isEmpty()) {
            Label placeholder = new Label("No screenings available for this film.");
            contentBox.getChildren().add(placeholder);
            pane.setDisable(true);
            pane.setText(cinema.getName() + " (No Screenings)");
        } else {
            for (Screening screening : screenings) {
                VBox screeningEntry = createScreeningBox(screening);
                contentBox.getChildren().add(screeningEntry);
            }
        }

        return pane;
    }


    private VBox createScreeningBox(Screening screening) {
        VBox screeningEntry = new VBox(5);
        screeningEntry.setStyle("-fx-background-color: #e8e8e8; -fx-padding: 10;");

        screeningEntry.getChildren().addAll(
                createBoldLabel("Date: ", screening.getScreeningDate().format(DATE_FORMAT)),
                createBoldLabel("Time: ", screening.getScreeningTime().toString()),
                createBoldLabel("End time: ", screening.getEndTime().toString()),
                createBoldLabel("Hall: ", String.valueOf(screening.getCinemaHall().getHallId())),
                createBoldLabel("Available seats: ", String.valueOf(screening.getNrOfAvailableSeats()))
        );

        Button bookNow = new Button("Book Now");
        if (screening.getNrOfAvailableSeats() == 0) {
            bookNow.setDisable(true);
        } else {
            bookNow.setOnAction(e -> {
                try {
                    navManager.navigateTo(NavigationManager.NavigationTarget.BOOKING, screening);
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            });
        }
        screeningEntry.getChildren().add(bookNow);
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
