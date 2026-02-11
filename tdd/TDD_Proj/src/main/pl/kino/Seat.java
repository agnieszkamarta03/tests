package pl.kino;
import java.util.Objects;

public class Seat {
    private final int row;
    private final int number;

    public Seat(int row, int number) {
        if (row < 1 || number < 1) {
            throw new IllegalArgumentException("Numer rzędu i miejsca musi być dodatni!");
        }
        this.row = row;
        this.number = number;
    }

    public int getRow() {
        return row;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Seat seat = (Seat) o;
        return row == seat.row && number == seat.number;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, number);
    }

    @Override
    public String toString() {
        return "Rząd " + row + ", Miejsce " + number;
    }
}