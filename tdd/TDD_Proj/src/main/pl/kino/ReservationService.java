package pl.kino;
public class ReservationService {
    private final CinemaHall cinemaHall;

    public ReservationService(CinemaHall cinemaHall) {
        this.cinemaHall = cinemaHall;
    }

    public SeatStatus checkSeatStatus(int row, int number) {

        if (cinemaHall.isSeatAvailable(row, number)) {
            return SeatStatus.FREE;
        }
        return SeatStatus.RESERVED;
    }

    public boolean reserveSeat(int row, int number) {
        try {
            cinemaHall.reserveSeat(row, number);
            return true; // Sukces
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public boolean cancelReservation(int row, int number) {
        try {
            cinemaHall.cancelReservation(row, number);
            return true; // Sukces
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}