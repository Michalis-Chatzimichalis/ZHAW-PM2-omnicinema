package ch.zhaw.it.pm2.omnicinema;

import ch.zhaw.it.pm2.omnicinema.model.Seat;
import ch.zhaw.it.pm2.omnicinema.model.SeatStatus;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class SeatTest {

    // TF_SEAT_01
    @ParameterizedTest
    @CsvSource({
            "null, 1, FREE",
            "'A', null, FREE",
            "'B', 2, null"
    })
    void testSeatConstructorWithNullValues(String row, String seatNumber, String seatStatus) {
        Character rowChar = "null".equals(row) ? null : row.charAt(0);
        Integer seatNum = "null".equals(seatNumber) ? null : Integer.parseInt(seatNumber);
        SeatStatus status = "null".equals(seatStatus) ? null : SeatStatus.valueOf(seatStatus);

        assertThrows(NullPointerException.class, () -> new Seat(rowChar, seatNum, status));
    }

    //TF_SEAT_02
    @ParameterizedTest
    @ValueSource(strings = {"BB", "Seat", "aaa"})
    void testSeatConstructorWithInvalidRow(String row) {
        assertThrows(IllegalArgumentException.class, () -> {
            char rowChar = row.charAt(0);
            int seatNumber = 1;
            SeatStatus seatStatus = SeatStatus.FREE;

            new Seat(rowChar, seatNumber, seatStatus);
        });
    }

    //TF_SEAT_03
    @ParameterizedTest
    @ValueSource(ints = {-5, -1, 0})
    void testSeatConstructorWithInvalidInt(int seatNumber) {
        char rowChar = 'A';
        SeatStatus seatStatus = SeatStatus.FREE;

        assertThrows(IllegalArgumentException.class, () -> new Seat(rowChar, seatNumber, seatStatus));
    }

    // TF_SEAT_04
    @ParameterizedTest
    @CsvSource({
            "'A', 5, FREE",
            "'B', 15, FREE",
            "'C', 2, FREE"
    })
    void testSeatConstructorWithValidStatusFree(char row) {
        int seatNumber = 1;
        SeatStatus seatStatus = SeatStatus.FREE;

        Seat seat = new Seat(row, seatNumber, seatStatus);

        assertEquals(row, seat.getRow());
        assertEquals(seatNumber, seat.getSeatNumber());
        assertEquals(seatStatus, seat.getSeatStatus());
    }

    // TF_SEAT_05
    @ParameterizedTest
    @CsvSource({
            "'A', 5, BOOKED",
            "'B', 30, BOOKED",
            "'C', 2, BOOKED"
    })
    void testSeatConstructorWithValidStatusBooked(char row) {
        int seatNumber = 1;
        SeatStatus seatStatus = SeatStatus.FREE;

        Seat seat = new Seat(row, seatNumber, seatStatus);

        assertEquals(row, seat.getRow());
        assertEquals(seatNumber, seat.getSeatNumber());
        assertEquals(seatStatus, seat.getSeatStatus());
    }

    // TF_SEAT_06
    // TF_SEAT_06
    @ParameterizedTest
    @CsvSource({
            "FREE, true",
            "BOOKED, false",
            "FREE, true",
    })
    void testSeatIsAvailable(SeatStatus seatStatus, boolean expected) {
        char row = 'A';
        int seatNumber = 1;

        Seat seat = new Seat(row, seatNumber, seatStatus);

        assertEquals(expected, seat.isAvailable());
    }
}
