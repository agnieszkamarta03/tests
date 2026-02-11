package pl.kino;

import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        CinemaHall hall = new CinemaHall(5, 5);
        ReservationService service = new ReservationService(hall);
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SYSTEM REZERWACJI KINOWEJ ===");
        System.out.println("Sala: 5 rzędów, 5 miejsc w każdym.");

        boolean running = true;
        while (running) {
            System.out.println("\nWybierz opcję:");
            System.out.println("1. Pokaż wolne miejsca");
            System.out.println("2. Zarezerwuj miejsce");
            System.out.println("3. Sprawdź status miejsca");
            System.out.println("4. Wyjdź");
            System.out.print("Twój wybór: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    List<Seat> available = hall.getAvailableSeats();
                    System.out.println("Liczba wolnych miejsc: " + available.size());
                    for (Seat seat : available) {
                        System.out.print("[" + seat.getRow() + "," + seat.getNumber() + "] ");
                    }
                    System.out.println();
                    break;

                case 2:
                    System.out.print("Podaj rząd: ");
                    int r = scanner.nextInt();
                    System.out.print("Podaj numer miejsca: ");
                    int n = scanner.nextInt();

                    boolean success = service.reserveSeat(r, n);

                    if (success) {
                        System.out.println("SUKCES! Zarezerwowano miejsce: " + r + "-" + n);
                    } else {
                        System.out.println("BŁĄD! Nie udało się zarezerwować (zajęte lub nieprawidłowe).");
                    }
                    break;

                case 3:
                    System.out.print("Podaj rząd: ");
                    int checkRow = scanner.nextInt();
                    System.out.print("Podaj numer miejsca: ");
                    int checkNum = scanner.nextInt();

                    try {
                        SeatStatus status = service.checkSeatStatus(checkRow, checkNum);
                        System.out.println("Status miejsca " + checkRow + "-" + checkNum + ": " + status);
                    } catch (Exception e) {
                        System.out.println(" Nieprawidłowy numer miejsca.");
                    }
                    break;

                case 4:
                    running = false;
                    System.out.println("Do widzenia!");
                    break;

                default:
                    System.out.println("Nie ma takiej opcji.");
            }
        }
    }
}