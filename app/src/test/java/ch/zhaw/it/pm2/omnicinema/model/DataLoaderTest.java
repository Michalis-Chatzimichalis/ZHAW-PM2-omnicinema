package ch.zhaw.it.pm2.omnicinema.model;

import org.junit.jupiter.api.Test;
import org.mockito.internal.matchers.Null;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.*;

public class DataLoaderTest {

    private final String dataFilePath = "data/testData.json";
    private final String emptyFilePath = "data/empty.json";

    @Test
    public void testLoadFromNonexistentFile() {
        DataLoader loader = createDataLoader();
        String nonExistentFilePath = "xyz/" + emptyFilePath;
        IOException exception = assertThrows(IOException.class, () ->
                loader.loadCinemasWithScreenings(nonExistentFilePath));
        assertEquals(nonExistentFilePath + " not found", exception.getMessage());
    }


    private DataLoader createDataLoader() {
        return new DataLoader();
    }

    @Test
    public void testLoadFromFile() throws IOException {
        DataLoader loader = createDataLoader();
        List<Cinema> cinemas = loader.loadCinemasWithScreenings(dataFilePath);
        assertNotNull(cinemas, "Cinemas list should not be null");
        assertFalse(cinemas.isEmpty(), "Cinemas list should not be empty when loading valid data");
    }


    @Test
    public void testLoadFromEmptyFile() throws IOException {
        DataLoader loader = createDataLoader();
        assertThrows(NullPointerException.class, () -> {
            List<Cinema> cinemas = loader.loadCinemasWithScreenings(emptyFilePath);
            assert (cinemas.isEmpty());
        });
    }


    @Test
    public void testLoadFromFileWithMissingValues() throws IOException {
        DataLoader loader = createDataLoader();
        List<Cinema> cinemas = loader.loadCinemasWithScreenings(dataFilePath);
        assertNotNull(cinemas, "Cinemas list should not be null even if some values are missing");
        assertFalse(cinemas.isEmpty(), "Cinemas list should not be empty if the file has valid data with some missing fields");
    }
}