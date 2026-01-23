package main.com.hotel.domain;

import java.time.LocalDate;

import main.com.hotel.exception.InvalidReservationException;

public class Reservation {

	private LocalDate startDate;
	private LocalDate endDate;
	private RoomType roomType;
	private HowMany howMany;

	public Reservation(LocalDate startDate, LocalDate endDate, RoomType roomType, HowMany howMany) {

		if (startDate == null || endDate == null) {
			throw new InvalidReservationException("Reservation dates cannot be null");
		}

		if (startDate.isAfter(endDate)) {
			throw new InvalidReservationException("Start date cannot be after end date");
		}

		if (howMany.getNumber() <= 0) {
			throw new InvalidReservationException("At least one room must be reserved");
		}
		this.startDate = startDate;
		this.endDate = endDate;
		this.roomType = roomType;
		this.howMany = howMany;
	}

	public RoomType getRoomType() {
		return roomType;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public HowMany getHowMany() {
		return howMany;
	}

	public void setHowMany(HowMany howMany) {
		this.howMany = howMany;
	}

	public void setRoomType(RoomType roomType) {
		this.roomType = roomType;
	}

	@Override
	public String toString() {
		return "Reservation [startDate=" + startDate + ", endDate=" + endDate + ", roomType=" + roomType + ", howMany="
				+ howMany + ", getRoomType()=" + getRoomType() + ", getStartDate()=" + getStartDate()
				+ ", getEndDate()=" + getEndDate() + ", getHowMany()=" + getHowMany() + ", getClass()=" + getClass()
				+ ", hashCode()=" + hashCode() + ", toString()=" + super.toString() + "]";
	}

}
