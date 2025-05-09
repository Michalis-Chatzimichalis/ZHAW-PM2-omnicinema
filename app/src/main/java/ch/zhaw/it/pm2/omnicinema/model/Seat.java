package ch.zhaw.it.pm2.omnicinema.model;

public class Seat {

    private final char row;
    private final int seatNumber;
    private SeatStatus seatStatus;

    public Seat(char row, int seatNumber, SeatStatus seatStatus) {
        if (!Character.isLetter(row)) {
            throw new IllegalArgumentException("Row must be a single alphabetic character.");
        }
        if (seatNumber <= 0) {
            throw new IllegalArgumentException("Seat number must be greater than 0.");
        }
        if (seatStatus == null) {
            throw new NullPointerException("Seat status cannot be null.");
        }
        this.row = row;
        this.seatNumber = seatNumber;
        this.seatStatus = seatStatus;
    }

    public boolean isAvailable() {
        return seatStatus == SeatStatus.FREE;
    }

    public char getRow() {
        return row;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public SeatStatus getSeatStatus() {
        return seatStatus;
    }

    public void setSeatStatus(SeatStatus seatStatus) {
        this.seatStatus = seatStatus;
    }
}
