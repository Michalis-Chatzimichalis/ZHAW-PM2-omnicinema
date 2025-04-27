package ch.zhaw.it.pm2.omnicinema.model;

import java.util.Date;
import java.util.List;

public class Cinema {

    private String cinemaName;
    private List<CinemaHall> cinemaHalls;
    private Location location;

    public Cinema(String cinemaName, List<CinemaHall> cinemaHalls, Location location) {
        this.cinemaName = cinemaName;
        this.cinemaHalls = cinemaHalls;
        this.location = location;
    }

    /**
     *
     * @param film the film title
     * @return the screenings of the given film
     */
    List<Screening> findScreeningsbyFilm(Film film){
        return null;
    }

    /**
     *
     * @param date the date of the screening
     * @return the screenings of the given date
     */
    List<Screening> findScreeningsbyDate(Date date) {
        return null;
    }
}
