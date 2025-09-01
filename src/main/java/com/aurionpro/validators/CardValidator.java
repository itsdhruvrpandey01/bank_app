package com.aurionpro.validators;

import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

public class CardValidator {

    // Luhn Algorithm
    public static boolean isValidCardNumber(String cardNumber) {
        if (cardNumber == null || !cardNumber.matches("\\d{13,19}")) return false;

        int sum = 0;
        boolean alternate = false;
        for (int i = cardNumber.length() - 1; i >= 0; i--) {
            int n = Integer.parseInt(cardNumber.substring(i, i + 1));
            if (alternate) {
                n *= 2;
                if (n > 9) n -= 9;
            }
            sum += n;
            alternate = !alternate;
        }
        return (sum % 10 == 0);
    }

    public static String getCardType(String cardNumber) {
        if (cardNumber == null) return "Unknown";

        if (cardNumber.startsWith("4")) return "VISA";
        if (cardNumber.matches("^5[1-5].*")) return "MasterCard";
        if (cardNumber.matches("^3[47].*")) return "American Express";
        if (cardNumber.matches("^6(?:011|5).*")) return "Discover";
        return "Unknown";
    }

    public static boolean isValidCVV(String cvv, String cardType) {
        if (cvv == null) return false;
        switch (cardType) {
            case "American Express":
                return cvv.matches("\\d{4}");
            case "VISA":
            case "MasterCard":
            case "Discover":
            default:
                return cvv.matches("\\d{3}");
        }
    }

    public static boolean isValidExpiry(String expiry) {
        try {
            DateTimeFormatter formatter = expiry.length() == 5
                    ? DateTimeFormatter.ofPattern("MM/yy")
                    : DateTimeFormatter.ofPattern("MM/yyyy");

            YearMonth expDate = YearMonth.parse(expiry, formatter);
            YearMonth current = YearMonth.now();

            return expDate.isAfter(current);
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isValidNameOnCard(String name) {
        return name != null && name.matches("^[A-Za-z ]{2,50}$");
    }

    public static boolean validateAll(String cardNumber, String expiry, String cvv, String name) {
        String type = getCardType(cardNumber);

        return isValidCardNumber(cardNumber)
                && isValidExpiry(expiry)
                && isValidCVV(cvv, type)
                && isValidNameOnCard(name);
    }
}
