package main.com.hotel.domain;


import java.util.ArrayList;
import java.util.List;

public class HotelChain {

    private final List<Hotel> hotels = new ArrayList<>();

    public void addHotel(Hotel hotel) {
        if (hotel == null) {
            throw new IllegalArgumentException("Hotel cannot be null");
        }
        hotels.add(hotel);
    }

    public boolean canMakeReservation(Hotel hotel, RoomType roomType) {
        return hotel.hasAvailableRoom(roomType);
    }
}
