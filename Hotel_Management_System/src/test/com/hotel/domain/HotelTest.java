package test.com.hotel.domain;


import org.junit.jupiter.api.Test;

import main.com.hotel.domain.Hotel;
import main.com.hotel.domain.Room;
import main.com.hotel.domain.RoomType;
import main.com.hotel.reserverdetail.Money;
import main.com.hotel.reserverdetail.Name;
import main.com.hotel.reserverdetail.RoomKind;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class HotelTest {

    @Test
    void shouldReturnTrueWhenRoomIsAvailable() {
        // Arrange
        Hotel hotel = new Hotel(new Name("Grand Hotel"));
        RoomType type = new RoomType(RoomKind.SINGLE, new Money(new BigDecimal("100")));
        Room room = new Room(1, type);
        hotel.addRoom(room);

        // Act
        boolean available = hotel.hasAvailableRoom(type);

        // Assert
        assertTrue(available);
    }
}
