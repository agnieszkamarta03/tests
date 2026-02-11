package pl.kino;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SeatTest {
    @Test
    void seatsWithSameRowAndNumberShouldBeEqual() {
        Seat seat1 = new Seat(1, 1);
        Seat seat2 = new Seat(1, 1);
        assertEquals(seat1, seat2);
    }

    @Test
    void seatsWithDifferentRowOrNumberShouldNotBeEqual() {
        Seat seat1 = new Seat(1, 1);
        Seat seat2 = new Seat(1, 2);
        assertNotEquals(seat1, seat2);
    }

    @Test
    void shouldThrowExceptionForInvalidCoordinates() {
        assertThrows(IllegalArgumentException.class, () -> new Seat(-1, 5));
        assertThrows(IllegalArgumentException.class, () -> new Seat(1, 0));
    }

//    @Test
//    void seatsWithDifferentRowOrNumberShouldNotBeEqual2() {
//        Seat seat1 = new Seat(1, 1);
//        Seat seat2 = new Seat(1, 2);
//        assertEquals(seat1, seat2);
//    }
}