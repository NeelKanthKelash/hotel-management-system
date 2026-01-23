package main.com.hotel.reserverdetail;

import java.time.YearMonth;
import java.util.Objects;

public class CreditCard {

    private final String cardNumber;
    private final String cardHolderName;
    private final YearMonth expiryDate;
    private final String cvv;

    public CreditCard(String cardNumber,
                      String cardHolderName,
                      YearMonth expiryDate,
                      String cvv) {

        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            throw new IllegalArgumentException("Invalid card number");
        }
        if (cardHolderName == null || cardHolderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid card holder name");
        }
        if (expiryDate == null || expiryDate.isBefore(YearMonth.now())) {
            throw new IllegalArgumentException("Card is expired");
        }
        if (cvv == null || !cvv.matches("\\d{3}")) {
            throw new IllegalArgumentException("Invalid CVV");
        }

        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
    }

    public String getMaskedCardNumber() {
        return "**** **** **** " + cardNumber.substring(12);
    }

    public YearMonth getExpiryDate() {
        return expiryDate;
    }

    @Override
    public String toString() {
        return "CreditCard{" +
                "cardHolderName='" + cardHolderName + '\'' +
                ", cardNumber='" + getMaskedCardNumber() + '\'' +
                ", expiryDate=" + expiryDate +
                '}';
    }
}
