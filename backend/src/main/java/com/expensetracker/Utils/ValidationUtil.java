package com.expensetracker.Utils;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import org.springframework.stereotype.Component;
import com.expensetracker.Exceptions.BadRequestException;

@Component
public class ValidationUtil {

    // for validate fields
    public static void validateFields(Object field, String fieldName) {
        if (field == null || (field instanceof String && ((String) field).trim().isEmpty())) {
             throw new BadRequestException(fieldName + " is required.");
        }
    }

    // for validate pattern of email
    private static final Pattern EMAIL_REGEX = Pattern
            .compile("^(?!.*\\.\\.)[a-zA-Z0-9][a-zA-Z0-9._%+-]*@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");

    public static boolean validateEmailFormat(String email) {
        return EMAIL_REGEX.matcher(email).matches();
    }

    // for validate popular domain
    private static final List<String> POPULAR_DOMAINS = Arrays.asList(
            "gmail.com", "yahoo.com", "outlook.com", "hotmail.com", "icloud.com");

    public static boolean validatePopularEmail(String email) {
        String domain = email.substring(email.indexOf('@') + 1).toLowerCase();
        return POPULAR_DOMAINS.contains(domain);
    }

    // for validate country phone patterns
    private static final Map<String, Pattern> COUNTRY_PHONE_PATTERNS = Map.of(

            "+91", Pattern.compile("^[6789]\\\\d{9}$"),
            "+1", Pattern.compile("^(\\d{10}|\\(\\d{3}\\)\\s?\\d{3}-\\d{4})$"), // USA/Canada
            "+44", Pattern.compile("^\\d{10,11}$"), // UK
            "+61", Pattern.compile("^\\d{9}$"), // Australia
            "+81", Pattern.compile("^\\d{9}$"), // Japan
            "+49", Pattern.compile("^\\d{10,11}$"), // Germany
            "+33", Pattern.compile("^\\d{9}$"), // France
            "+55", Pattern.compile("^\\d{10,11}$"), // Brazil
            "+971", Pattern.compile("^\\d{9}$"), // UAE
            "+7", Pattern.compile("^\\d{10}$") // Russia

    );

    public static boolean validatePhoneNumber(String countryCode, String phoneNumber) {
        phoneNumber = phoneNumber.replaceAll("[\\s()-]", ""); // Remove spaces, dashes, brackets
        return COUNTRY_PHONE_PATTERNS.containsKey(countryCode) &&
                COUNTRY_PHONE_PATTERNS.get(countryCode).matcher(phoneNumber).matches();
    }// for check password strength

    public static boolean checkPasswordStrength(String password) {
        return password.matches(".*[A-Z].*") && // Uppercase
                password.matches(".*[a-z].*") && // Lowercase
                password.matches(".*\\d.*") && // Number
                password.matches(".*[!@#$%^&*].*") && // Special char
                password.length() >= 8 && // Min 8 chars
                password.length() <= 16; // Max 16 char
    }

}
