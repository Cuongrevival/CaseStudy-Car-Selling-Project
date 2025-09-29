package Validate;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validate {
    private static final String CAR_ID = "^C\\d{3}$";
    private static final String CAR_TYPE = "Toyota|Mahindra|Honda";
    private static final String CUSTOMER_NAME = "^[A-ZÀ-Ỹ][a-zà-ỹ]+(\\s[A-ZÀ-Ỹ][a-zà-ỹ]+)*$";
    private static final String CUSTOMER_ID = "^CRC-\\d{3}$";
    static Pattern pattern = Pattern.compile(CAR_ID);
    static Pattern pattern2 = Pattern.compile(CAR_TYPE);
    static Pattern pattern3 = Pattern.compile(CUSTOMER_NAME);
    static Pattern pattern4 = Pattern.compile(CUSTOMER_ID);


    public boolean validateCarID(String carID) {
        Matcher matcher = pattern.matcher(carID);
        if (!matcher.matches()) {
            System.err.println("Invalid Car ID");
            return false;
        }
        return true;
    }
    public boolean validateCarType(String carType) {
        Matcher matcher = pattern2.matcher(carType);
        if (!matcher.matches()) {
            System.err.println("Invalid Car Type");
            return false;
        }
        return true;
    }
    public boolean validateCustomerName(String customerName) {
        Matcher matcher = pattern3.matcher(customerName);
        if (!matcher.matches()) {
            System.err.println("Invalid Customer Name");
            return false;
        }
        return true;
    }
    public boolean validateCustomerID(String customerID) {
        Matcher matcher = pattern4.matcher(customerID);
        if (!matcher.matches()) {
            System.err.println("Invalid Customer ID");
            return false;
        }
        return true;
    }
}
