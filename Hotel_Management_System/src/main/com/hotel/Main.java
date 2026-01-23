package main.com.hotel;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;

import main.com.hotel.domain.Guest;
import main.com.hotel.domain.Hotel;
import main.com.hotel.domain.HotelChain;
import main.com.hotel.domain.HowMany;
import main.com.hotel.domain.Reservation;
import main.com.hotel.domain.Room;
import main.com.hotel.domain.RoomType;
import main.com.hotel.reserverdetail.CreditCard;

import main.com.hotel.reserverdetail.Money;
import main.com.hotel.reserverdetail.Name;
import main.com.hotel.reserverdetail.RoomKind;

public class Main {

    public static void main(String[] args) {

        HotelChain chain = new HotelChain();

        Hotel hotel = new Hotel(new Name("Grand Hotel"));
        chain.addHotel(hotel);
        

        RoomType single = new RoomType(
                RoomKind.SINGLE,
                new Money(new BigDecimal("150.00"))
        );
        

        Room room101 = new Room(101, single);
        hotel.addRoom(room101);
        
        HowMany roomsCount = new HowMany(1);
        

        
        Guest guest = new Guest(new Name("Neel"), null);
        
        
        Reservation reservation = new Reservation(
                LocalDate.now(),
                LocalDate.of(2026, 2, 1),
                single, roomsCount
        );
        CreditCard card = new CreditCard(
                "1234567812345678",
                "Neel Kanth",
                YearMonth.of(2027, 5),
                "123"
        );
       


        
		/*
		 * if (chain.canMakeReservation(hotel, deluxe)) { room101.assignGuest(guest);
		 * System.out.println("Reservation successful for " +
		 * guest.getName().getValue());
		 * 
		 * }
		 */
        System.out.println("=== Reservation Details ===");
        System.out.println("Hotel: " + hotel);
        System.out.println("Guest Name: " + guest.getName().getValue());
        System.out.println("Number of rooms reserved: " + roomsCount);
        System.out.println("Room Number: " + room101.getNumber());
        System.out.println("Room Type: " + room101.getRoomType().getKind());
        System.out.println("Room Price: " + room101.getRoomType().getCost().getAmount());
        System.out.println("Reservation Status: SUCCESSFUL");
        System.out.println("Stay From: " + reservation.getStartDate());
        System.out.println("Stay To  : " + reservation.getEndDate());
        
    }
    
}
