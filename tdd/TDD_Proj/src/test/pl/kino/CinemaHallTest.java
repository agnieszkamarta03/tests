package pl.kino;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CinemaHallTest {

    @Test
    void seatShouldBeAvailableInitially() {
        CinemaHall hall = new CinemaHall(10, 10);
        assertTrue(hall.isSeatAvailable(1, 2));
    }

    @Test
    void reservationShouldMakeSeatUnavailable() {
        CinemaHall hall = new CinemaHall(10, 10);
        hall.reserveSeat(3, 3);
        assertFalse(hall.isSeatAvailable(3, 3));
    }

    @Test
    void exceptionWhenReservingSeatThatDoesNotExist() {
        CinemaHall hall = new CinemaHall(10, 10);
        // Oczekujemy błędu, bo rząd 11 nie istnieje
        assertThrows(Exception.class, () -> hall.reserveSeat(11, 10));
    }

    @Test
    void exceptionWhenReservingOccupiedSeat() {
        CinemaHall hall = new CinemaHall(10, 10);
        hall.reserveSeat(2, 2);
        // Oczekujemy błędu, bo miejsce jest zajęte
        assertThrows(Exception.class, () -> hall.reserveSeat(2, 2));
    }

    @Test
    void cancellingSeatShouldMakeSeatAvailable() {
        CinemaHall hall = new CinemaHall(10, 10);
        hall.reserveSeat(2, 2);
        hall.cancelReservation(2, 2);

        assertTrue(hall.isSeatAvailable(2, 2));
    }

    @Test
    void gettingAvailableSeatsShouldReturnFullHallInitially() {
        CinemaHall hall = new CinemaHall(10, 10);
        int totalSeats = 100;
        List<Seat> available = hall.getAvailableSeats();


        assertEquals(totalSeats, available.size());
        assertTrue(available.contains(new Seat(1, 1)));
    }

    @Test
    void gettingAvailableSeatsShouldNotShowOccupiedSeats() {
        CinemaHall hall = new CinemaHall(10, 10);
        int totalSeats = 100;

        hall.reserveSeat(1, 1);
        List<Seat> available = hall.getAvailableSeats();

        // Lista musi być mniejsza o 1
        assertEquals(totalSeats - 1, available.size());
        // Lista nie może zawierać zajętego miejsca
        assertFalse(available.contains(new Seat(1, 1)));
    }
}