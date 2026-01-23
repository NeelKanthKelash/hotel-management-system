package main.com.hotel.domain;

public class Room {

    private final int number;
    private final RoomType roomType;
    private Guest guest;

    public Room(int number, RoomType roomType) {
        if (number <= 0) {
            throw new IllegalArgumentException("Room number must be positive");
        }
        if (roomType == null) {
            throw new IllegalArgumentException("RoomType cannot be null");
        }
        this.number = number;
        this.roomType = roomType;
    }

    public boolean isAvailable() {
        return guest == null;
    }

    public void assignGuest(Guest guest) {
        if (!isAvailable()) {
            throw new IllegalStateException("Room already occupied");
        }
        this.guest = guest;
    }

    public void removeGuest() {
        this.guest = null;
    }

    public int getNumber() {
        return number;
    }

    public RoomType getRoomType() {
        return roomType;
    }

	@Override
	public String toString() {
		return "Room [number=" + number + ", roomType=" + roomType + ", guest=" + guest + ", isAvailable()="
				+ isAvailable() + ", getNumber()=" + getNumber() + ", getRoomType()=" + getRoomType() + ", getClass()="
				+ getClass() + ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}
}
