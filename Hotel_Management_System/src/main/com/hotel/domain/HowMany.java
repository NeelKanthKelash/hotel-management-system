package main.com.hotel.domain;

public final class HowMany {

    private final int number;

    public HowMany(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Guest must be greater than zero");
        }
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public String toString() {
        return String.valueOf(number);
    }
}
