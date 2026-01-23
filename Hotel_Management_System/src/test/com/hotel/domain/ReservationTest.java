package test.com.hotel.domain;


import org.junit.jupiter.api.Test;

import main.com.hotel.domain.HowMany;
import main.com.hotel.domain.Reservation;
import main.com.hotel.domain.RoomType;
import main.com.hotel.exception.InvalidReservationException;
import main.com.hotel.reserverdetail.Money;
import main.com.hotel.reserverdetail.RoomKind;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ReservationTest {

    private HowMany roomsCount;

	@Test
    void shouldCreateValidReservation() {
        // Arrange
        RoomType type = new RoomType(RoomKind.DELUXE, new Money(new BigDecimal("150")));

        // Act
        Reservation reservation = new Reservation(
                LocalDate.now(),
                LocalDate.now().plusDays(2),
                type, roomsCount
        );

        // Assert
        assertNotNull(reservation);
    }

    @Test
    void shouldThrowExceptionWhenStartDateAfterEndDate() {
        // Arrange
        RoomType type = new RoomType(RoomKind.DELUXE, new Money(new BigDecimal("150")));

        LocalDate.now();
		// Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> new Reservation(
                        LocalDate.now().plusDays(5),
                        LocalDate.now(),
                        type, roomsCount
                ));
    }
    @Test
    void shouldThrowExceptionWhenDatesAreInvalid() {
        RoomType type = new RoomType(RoomKind.DELUXE, new Money(new BigDecimal("150")));

        assertThrows(InvalidReservationException.class, () ->
                new Reservation(
                        LocalDate.of(2025, 6, 15),
                        LocalDate.of(2025, 6, 10),
                        type,
                        new HowMany(1)
                )
        );
    }

}
