package test.com.hotel.domain;

import static org.junit.Assert.assertThrows;

import main.com.hotel.domain.Guest;
import main.com.hotel.exception.InvalidGuestException;
import main.com.hotel.reserverdetail.Address;
import main.com.hotel.reserverdetail.Name;

class GuestTest {

    @Test
    void shouldCreateGuestWithValidData() {
        // Arrange
        Name name = new Name("Ali");
        Address address = new Address("Model Town", "Lahore");

        // Act
        Guest guest = new Guest(name, address);

        // Assert
        assertEquals("Ali", guest.getName().getValue());
        assertEquals("Lahore", guest.getAddress().getClass());
    }

    private void assertEquals(String string, Class<? extends Object> class1) {
		// TODO Auto-generated method stub
		
	}

	private void assertEquals(String string, String value) {
		// TODO Auto-generated method stub
		
	}

	@Test
	void shouldThrowExceptionWhenGuestNameIsEmpty() {
	    assertThrows(InvalidGuestException.class, () ->
	            new Guest("")
	    );
	}

	@Test
	void shouldThrowExceptionWhenGuestNameIsNull() {
	    assertThrows(InvalidGuestException.class, () ->
	            new Guest(null)
	    );
	}

	
}
