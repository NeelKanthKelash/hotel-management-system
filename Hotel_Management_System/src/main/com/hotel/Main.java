package main.com.hotel;


import java.math.BigDecimal;
import java.time.LocalDate;

import main.com.hotel.domain.Guest;
import main.com.hotel.domain.Hotel;
import main.com.hotel.domain.HotelChain;
import main.com.hotel.domain.Reservation;
import main.com.hotel.domain.Room;
import main.com.hotel.domain.RoomType;
import main.com.hotel.reserverdetail.Money;
import main.com.hotel.reserverdetail.Name;
import main.com.hotel.reserverdetail.RoomKind;

public class Main {

    public static void main(String[] args) {

        HotelChain chain = new HotelChain();

        Hotel hotel = new Hotel(new Name("Grand Hotel"));
        chain.addHotel(hotel);
        

        RoomType deluxe = new RoomType(
                RoomKind.DELUXE,
                new Money(new BigDecimal("150.00"))
        );
        

        Room room101 = new Room(101, deluxe);
        hotel.addRoom(room101);
        

        Guest guest = new Guest(new Name("Ali"));
        System.out.println("Guest: "+guest);
        
        Reservation reservation = new Reservation(
                LocalDate.now(),
                LocalDate.now().plusDays(2),
                deluxe
        );
        
        

        if (chain.canMakeReservation(hotel, deluxe)) {
            room101.assignGuest(guest);
            System.out.println("Reservation successful for " + guest.getName().getValue());
            System.out.println("Guest details: ");
        }
        
    }
    
}
