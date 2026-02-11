package pl.kino;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ReservationServiceTest {

    @Test
    void shouldReturnFreeStatusForEmptySeat() {
        CinemaHall hall = new CinemaHall(5, 5);
        ReservationService service = new ReservationService(hall);

        SeatStatus status = service.checkSeatStatus(1, 1);

        assertEquals(SeatStatus.FREE, status);
    }

    @Test
    void shouldReturnReservedStatusForOccupiedSeat() {
        CinemaHall hall = new CinemaHall(5, 5);
        ReservationService service = new ReservationService(hall);
        hall.reserveSeat(1, 1);

        SeatStatus status = service.checkSeatStatus(1, 1);

        assertEquals(SeatStatus.RESERVED, status);
    }

    @Test
    void shouldReturnTrueWhenReservationIsSuccessful() {
        CinemaHall hall = new CinemaHall(5, 5);
        ReservationService service = new ReservationService(hall);

        boolean result = service.reserveSeat(2, 2);

        assertTrue(result);
        assertFalse(hall.isSeatAvailable(2, 2));
    }

    @Test
    void shouldReturnFalseWhenSeatIsAlreadyOccupied() {
        CinemaHall hall = new CinemaHall(5, 5);
        ReservationService service = new ReservationService(hall);

        hall.reserveSeat(3, 3); // Ktoś już zajął to miejsce

        // Próbujemy zarezerwować to samo miejsce
        boolean result = service.reserveSeat(3, 3);

        assertFalse(result);
    }

    @Test
    void shouldReturnFalseWhenSeatDoesNotExist() {
        CinemaHall hall = new CinemaHall(5, 5);
        ReservationService service = new ReservationService(hall);

        // Próbujemy zarezerwować miejsce spoza sali
        boolean result = service.reserveSeat(99, 99);

        assertFalse(result);
    }

    @Test
    void shouldCancelReservationSuccessfully() {
        CinemaHall hall = new CinemaHall(5, 5);
        ReservationService service = new ReservationService(hall);
        hall.reserveSeat(2, 2);

        boolean result = service.cancelReservation(2, 2);

        assertTrue(result);
        assertTrue(hall.isSeatAvailable(2, 2));
    }
}