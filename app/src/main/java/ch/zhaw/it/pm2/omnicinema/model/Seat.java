package ch.zhaw.it.pm2.omnicinema.model;

public class Seat {

    private final char row;
    private final int seatNumber;
    private SeatStatus seatStatus;

    public Seat(char row, int seatNumber, SeatStatus seatStatus) {
        this.row = row;
        this.seatNumber = seatNumber;
        this.seatStatus = seatStatus;
    }

    public boolean isAvailable() {
        return seatStatus == SeatStatus.FREE;
    }

    public Seat getSeat() {
        return this;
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
