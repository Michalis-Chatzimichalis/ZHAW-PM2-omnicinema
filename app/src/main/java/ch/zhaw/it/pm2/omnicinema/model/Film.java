package ch.zhaw.it.pm2.omnicinema.model;

import java.util.List;

public record Film(
        String title,
        Language language,
        List<Genre> genres,
        AgeRestriction ageRestriction,
        String description,
        int duration,
        String posterImage
) {
    public Film {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be null or blank.");
        }
        if (language == null) {
            throw new IllegalArgumentException("Language cannot be null.");
        }
        if (genres == null || genres.isEmpty()) {
            throw new IllegalArgumentException("A film must have at least one genre.");
        }
        if (ageRestriction == null) {
            throw new IllegalArgumentException("Age restriction cannot be null.");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Description cannot be null or blank.");
        }
        if (duration <= 0) {
            throw new IllegalArgumentException("Duration must be greater than 0.");
        }
        if (posterImage == null || posterImage.isBlank()) {
            throw new IllegalArgumentException("Poster image cannot be null or blank.");
        }
    }
}