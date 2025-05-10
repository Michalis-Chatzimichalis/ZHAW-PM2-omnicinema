package ch.zhaw.it.pm2.omnicinema.model;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataLoader {

    /**
     * Loads the cinema data from the JSON file and returns a list of cinemas with their screenings.
     *
     * @return List of Cinema objects with their screenings.
     * @throws Exception if there is an error loading or parsing the data.
     */
    public List<Cinema> loadCinemasWithScreenings(String filePath) throws IOException {
        JsonNode root = loadJsonRoot(filePath);
        Map<String, Film> filmMap = parseFilms(root.get("films"));
        return parseCinemas(root.get("cinemas"), filmMap);
    }

    private JsonNode loadJsonRoot(String filePath) throws IOException {
        InputStream is = DataLoader.class.getClassLoader().getResourceAsStream(filePath);
        if (is == null) throw new IOException(filePath + " not found");
        return new ObjectMapper().readTree(is);
    }

    private Map<String, Film> parseFilms(JsonNode filmsNode) {
        ObjectMapper mapper = new ObjectMapper();
        Map<String, Film> filmMap = new HashMap<>();
        for (JsonNode filmNode : filmsNode) {
            Film film = new Film(
                    filmNode.get("title").asText(),
                    Language.valueOf(filmNode.get("language").asText()),
                    mapper.convertValue(
                            filmNode.get("genres"),
                            TypeFactory.defaultInstance().constructCollectionType(List.class, Genre.class)
                    ),
                    AgeRestriction.valueOf(filmNode.get("ageRestriction").asText()),
                    filmNode.get("description").asText(),
                    filmNode.get("duration").asInt(),
                    filmNode.get("posterImage").asText()
            );
            filmMap.put(film.title(), film);
        }
        return filmMap;
    }

    private List<Cinema> parseCinemas(JsonNode cinemasNode, Map<String, Film> filmMap) {
        List<Cinema> cinemas = new ArrayList<>();
        for (JsonNode cinemaNode : cinemasNode) {
            cinemas.add(parseCinema(cinemaNode, filmMap));
        }
        return cinemas;
    }

    private Cinema parseCinema(JsonNode cinemaNode, Map<String, Film> filmMap) {
        Location location = Location.valueOf(cinemaNode.get("location").asText());
        List<CinemaHall> halls = new ArrayList<>();

        for (JsonNode hallNode : cinemaNode.get("halls")) {
            halls.add(parseHall(hallNode, filmMap));
        }

        return new Cinema(cinemaNode.get("name").asText(), halls, location);
    }

    private CinemaHall parseHall(JsonNode hallNode, Map<String, Film> filmMap) {
        int hallId = hallNode.get("id").asInt();

        List<Seat> seats = new ArrayList<>();
        for (JsonNode seatNode : hallNode.get("seats")) {
            seats.add(new Seat(
                    seatNode.get("row").asText().charAt(0),
                    seatNode.get("number").asInt(),
                    SeatStatus.valueOf(seatNode.get("status").asText())
            ));
        }
        int capacity = seats.size();
        CinemaHall hall = new CinemaHall(hallId, capacity, seats);
        for (JsonNode screeningNode : hallNode.get("screenings")) {
            Film film = filmMap.get(screeningNode.get("film").asText());
            if (film != null) {
                Screening screening = new Screening(
                        hall,
                        film,
                        LocalDate.parse(screeningNode.get("date").asText()),
                        LocalTime.parse(screeningNode.get("time").asText()),
                        LocalTime.parse(screeningNode.get("endTime").asText())
                );
                hall.addScreening(screening);
            } else {
                System.err.println("Film not found for screening: " + screeningNode.get("film").asText());
            }
        }

        return hall;
    }
}
