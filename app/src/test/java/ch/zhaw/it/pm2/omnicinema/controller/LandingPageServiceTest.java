package ch.zhaw.it.pm2.omnicinema.controller;

import ch.zhaw.it.pm2.omnicinema.model.*;
import ch.zhaw.it.pm2.omnicinema.observer.Observable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

class LandingPageServiceTest {

    private Cinema cinema1;
    private Cinema cinema2;
    private Screening screening1;
    private Screening screening2;
    private Screening screening3;

    private Observable<List<Screening>> observableMock;

    private LandingPageService landingPageService;

    @BeforeEach
    void setUp() {
        cinema1 = mock(Cinema.class);
        cinema2 = mock(Cinema.class);

        screening1 = mock(Screening.class);
        screening2 = mock(Screening.class);
        screening3 = mock(Screening.class);

        when(cinema1.getAllScreenings()).thenReturn(List.of(screening1, screening2));
        when(cinema2.getAllScreenings()).thenReturn(List.of(screening3));

        landingPageService = new LandingPageService(List.of(cinema1, cinema2));
    }

    /**
     * Test case: TF_LPS_01
     * Description: Test the constructor of LandingPageService with null cinemas parameter.
     */
    @Test
    void testInitialFilteredScreeningsIsAllScreenings() {
        List<Screening> result = landingPageService.getCurrentFilteredScreenings();
        assertEquals(3, result.size());
        assertTrue(result.containsAll(List.of(screening1, screening2, screening3)));
    }

    /**
     * Test case: TF_LPS_02
     * Description: Test the constructor of LandingPageService with empty cinemas parameter.
     */
    @Test
    void testHandleResetFiltersRestoresAllScreenings() {
        when(cinema1.getAllScreenings()).thenReturn(List.of(screening1));
        when(cinema2.getAllScreenings()).thenReturn(List.of(screening2));

        landingPageService.handleResetFilters();

        List<Screening> result = landingPageService.getCurrentFilteredScreenings();
        assertEquals(2, result.size());
        assertTrue(result.containsAll(List.of(screening1, screening2)));
    }

    /**
     * Test case: TF_LPS_03
     * Description: Test the constructor of LandingPageService with empty cinemas parameter.
     */
    @Test
    void testHandleApplyFiltersWithGenre() {
        Genre genre = mock(Genre.class);
        when(cinema1.findScreeningsByGenres(List.of(genre))).thenReturn(List.of(screening1));
        when(cinema2.findScreeningsByGenres(List.of(genre))).thenReturn(List.of());

        landingPageService.handleApplyFilters(List.of(genre), null, null, null, null);

        List<Screening> result = landingPageService.getCurrentFilteredScreenings();
        assertEquals(1, result.size());
        assertTrue(result.contains(screening1));
    }

    /**
     * Test case: TF_LPS_04
     * Description: Test the constructor of LandingPageService with empty cinemas parameter.
     */
    @Test
    void testHandleApplyFiltersWithAllFilters() {
        Genre genre = mock(Genre.class);
        Language language = mock(Language.class);
        Location location = mock(Location.class);
        AgeRestriction age = mock(AgeRestriction.class);
        LocalDate date = LocalDate.now();

        when(cinema1.findScreeningsByGenres(any())).thenReturn(List.of(screening1, screening2));
        when(cinema2.findScreeningsByGenres(any())).thenReturn(List.of(screening3));
        when(cinema1.findScreeningsByLanguage(any())).thenReturn(List.of(screening1));
        when(cinema2.findScreeningsByLanguage(any())).thenReturn(List.of());
        when(cinema1.findScreeningsByLocation(any())).thenReturn(List.of(screening1));
        when(cinema2.findScreeningsByLocation(any())).thenReturn(List.of());
        when(cinema1.findScreeningsByAgeRestriction(any())).thenReturn(List.of(screening1));
        when(cinema2.findScreeningsByAgeRestriction(any())).thenReturn(List.of());
        when(cinema1.findScreeningsByDate(any())).thenReturn(List.of(screening1));
        when(cinema2.findScreeningsByDate(any())).thenReturn(List.of());

        landingPageService.handleApplyFilters(
                List.of(genre), language, location, age, date
        );

        List<Screening> result = landingPageService.getCurrentFilteredScreenings();
        assertEquals(1, result.size());
        assertEquals(screening1, result.get(0));
    }
}
