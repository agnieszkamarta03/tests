package pl.kino;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CinemaHall {
    private final int rows;
    private final int seatsPerRow;
    private final Set<Seat> occupiedSeats;

    public CinemaHall(int rows, int seatsPerRow) {
        this.rows = rows;
        this.seatsPerRow = seatsPerRow;
        this.occupiedSeats = new HashSet<>();
    }

    public boolean isSeatAvailable(int row, int number) {
        validateCoordinates(row, number);
        Seat seat = new Seat(row, number);
        return !occupiedSeats.contains(seat);
    }

    public void reserveSeat(int row, int number) {
        validateCoordinates(row, number);
        Seat seat = new Seat(row, number);

        if (occupiedSeats.contains(seat)) {
            throw new IllegalStateException("Miejsce jest już zajęte!");
        }

        occupiedSeats.add(seat);
    }

    public void cancelReservation(int row, int number) {
        validateCoordinates(row, number);
        Seat seat = new Seat(row, number);

        if (!occupiedSeats.contains(seat)) {
            throw new IllegalStateException("To miejsce jest wolne, nie można go anulować!");
        }

        occupiedSeats.remove(seat);
    }

    public List<Seat> getAvailableSeats() {
        List<Seat> available = new ArrayList<>();
        for (int r = 1; r <= rows; r++) {
            for (int s = 1; s <= seatsPerRow; s++) {
                Seat seat = new Seat(r, s);
                if (!occupiedSeats.contains(seat)) {
                    available.add(seat);
                }
            }
        }
        return available;
    }

    private void validateCoordinates(int row, int number) {
        if (row < 1 || row > rows || number < 1 || number > seatsPerRow) {
            throw new IllegalArgumentException("Nieprawidłowy numer miejsca: " + row + "-" + number);
        }
    }
}