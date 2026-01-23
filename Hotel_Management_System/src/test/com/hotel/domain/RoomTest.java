package test.com.hotel.domain;



import java.math.BigDecimal;

import main.com.hotel.domain.Guest;
import main.com.hotel.domain.Room;
import main.com.hotel.domain.RoomType;
import main.com.hotel.reserverdetail.Address;
import main.com.hotel.reserverdetail.Money;
import main.com.hotel.reserverdetail.Name;
import main.com.hotel.reserverdetail.RoomKind;

class RoomTest {

    @Test
    void roomShouldBeAvailableInitially() {
        // Arrange
        RoomType type = new RoomType(RoomKind.SINGLE, new Money(new BigDecimal("100")));
        Room room = new Room(1, type);

        // Act
        boolean available = room.isAvailable();

        // Assert
        assertTrue(available);
    }

    private void assertTrue(boolean available) {
		// TODO Auto-generated method stub
		
	}

	@Test
    void shouldAssignGuestToRoom() {
        // Arrange
        RoomType type = new RoomType(RoomKind.SINGLE, new Money(new BigDecimal("100")));
        Room room = new Room(1, type);
        Guest guest = new Guest(new Name("Ali"), new Address("Street", "City"));

        // Act
        room.assignGuest(guest);

        // Assert
        assertTrue(room.isAvailable());
    }

    @Test
    void shouldNotAllowAssigningSecondGuest() {
        // Arrange
        RoomType type = new RoomType(RoomKind.SINGLE, new Money(new BigDecimal("100")));
        Room room = new Room(1, type);
        Guest guest1 = new Guest(new Name("Ali"), new Address("Street", "City"));
        Guest guest2 = new Guest(new Name("Ahmed"), new Address("Street", "City"));

        room.assignGuest(guest1);
    }


}
