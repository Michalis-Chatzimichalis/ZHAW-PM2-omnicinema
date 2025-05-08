package ch.zhaw.it.pm2.omnicinema;

import ch.zhaw.it.pm2.omnicinema.model.*;
import java.io.InputStream;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

public class DataLoader {

    public static List<Cinema> loadCinemasWithScreenings() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        InputStream is = DataLoader.class.getClassLoader().getResourceAsStream("data/data.json");
        if (is == null) throw new IllegalStateException("data.json not found");

        JsonNode root = mapper.readTree(is);

        // Parse films
        Map<String, Film> filmMap = new HashMap<>();
        for (JsonNode filmNode : root.get("films")) {
            Film film = new Film(
                    filmNode.get("title").asText(),
                    Language.valueOf(filmNode.get("language").asText()),
                    mapper.convertValue(filmNode.get("genres"), TypeFactory.defaultInstance().constructCollectionType(List.class, Genre.class)),
                    AgeRestriction.valueOf(filmNode.get("ageRestriction").asText()),
                    filmNode.get("description").asText(),
                    filmNode.get("duration").asInt(),
                    filmNode.get("posterImage").asText()
            );
            filmMap.put(film.title(), film);
        }

        List<Cinema> cinemas = new ArrayList<>();
        for (JsonNode cinemaNode : root.get("cinemas")) {
            Location location = Location.valueOf(cinemaNode.get("location").asText());
            List<CinemaHall> halls = new ArrayList<>();

            for (JsonNode hallNode : cinemaNode.get("halls")) {
                int hallId = hallNode.get("id").asInt();
                int capacity = hallNode.get("capacity").asInt();

                List<Seat> seats = new ArrayList<>();
                for (JsonNode seatNode : hallNode.get("seats")) {
                    seats.add(new Seat(
                            seatNode.get("row").asText().charAt(0),
                            seatNode.get("number").asInt(),
                            SeatStatus.valueOf(seatNode.get("status").asText())
                    ));
                }

                CinemaHall hall = new CinemaHall(hallId, capacity, seats);

                for (JsonNode screeningNode : hallNode.get("screenings")) {
                    Screening screening = new Screening(
                            hall,
                            filmMap.get(screeningNode.get("film").asText()),
                            LocalDate.parse(screeningNode.get("date").asText()),
                            LocalTime.parse(screeningNode.get("time").asText()),
                            LocalTime.parse(screeningNode.get("endTime").asText())
                    );
                    hall.addScreening(screening);
                }

                halls.add(hall);
            }

            cinemas.add(new Cinema(
                    cinemaNode.get("name").asText(),
                    halls,
                    location
            ));
        }

        return cinemas;
    }
}
