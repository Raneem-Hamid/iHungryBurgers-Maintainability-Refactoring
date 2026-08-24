/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

/**
 *
 * @author TN_Master
 */
public class Validate {

    public static boolean isValidOrderId(String orderId) {
        if (orderId == null || orderId.isEmpty()) {
            return false;
        }

        return orderId.charAt(0) == 'O';
    }
    
    public static boolean isValidCustomerId(String customerId) {
        return customerId != null && customerId.startsWith("C");
    }
    
    public static boolean isValidCustomerName(String customerName) {
    return customerName != null && !customerName.trim().isEmpty();
}

public static boolean isInteger(String value) {
    if (value == null || value.trim().isEmpty()) {
        return false;
    }

    try {
        Integer.parseInt(value.trim());
        return true;
    } catch (NumberFormatException e) {
        return false;
    }
}

public static boolean isPositiveInteger(String value) {
    return isInteger(value) && Integer.parseInt(value.trim()) > 0;
}
}
