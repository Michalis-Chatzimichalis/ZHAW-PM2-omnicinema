package ch.zhaw.it.pm2.omnicinema.model;

import java.util.List;

public record Film() {

    private static String title;
    private static Language language;
    private static List<Genre> genres;
    private static AgeRestriction ageRestriction;
    private static String description;
    private static int duration;

}
