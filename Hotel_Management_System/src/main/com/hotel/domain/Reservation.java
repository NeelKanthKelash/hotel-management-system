package main.com.hotel.domain;

import java.time.LocalDate;

public class Reservation {

    private final LocalDate startDate;
    private final LocalDate endDate;
    private final RoomType roomType;

    public Reservation(LocalDate startDate, LocalDate endDate, RoomType roomType) {
        if (startDate == null || endDate == null || roomType == null) {
            throw new IllegalArgumentException("Reservation fields cannot be null");
        }
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date must be before end date");
        }
        this.startDate = startDate;
        this.endDate = endDate;
        this.roomType = roomType;
    }

    public RoomType getRoomType() {
        return roomType;
    }
}
