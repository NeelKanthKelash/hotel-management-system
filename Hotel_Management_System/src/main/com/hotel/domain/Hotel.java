package main.com.hotel.domain;


import java.util.ArrayList;
import java.util.List;

import main.com.hotel.reserverdetail.Name;

public class Hotel {

    private final Name name;
    private final List<Room> rooms = new ArrayList<>();

    public Hotel(Name name) {
        if (name == null) {
            throw new IllegalArgumentException("Hotel name cannot be null");
        }
        this.name = name;
    }

    public void addRoom(Room room) {
        if (room == null) {
            throw new IllegalArgumentException("Room cannot be null");
        }
        rooms.add(room);
    }

    public boolean hasAvailableRoom(RoomType type) {
        return rooms.stream()
                .anyMatch(r -> r.getRoomType().equals(type) && r.isAvailable());
    }
    @Override
    public String toString() {
        return "Hotel{name='" + name.getValue() + "'}";
    }

	
    
}
