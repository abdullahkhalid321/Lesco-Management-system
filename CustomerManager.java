/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment1;

/**
 *
 * @author DELL
 */
import java.io.*;

public class CustomerManager {
    private static final String CUSTOMERS_FILE = "CustomerInfo.txt";
    private final NadraDBManager nadraDBManager = new NadraDBManager();
    public String[] findCustomer(int customerId) {
        try (BufferedReader reader = new BufferedReader(new FileReader(CUSTOMERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] details = line.split(",");
                if (Integer.parseInt(details[0]) == customerId) {
                    return details;
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading from file: " + e.getMessage());
        }
        return null;
    }

    public int generateUniqueCustomerId() {
        int highestId = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(CUSTOMERS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] details = line.split(",");
                int id = Integer.parseInt(details[0]);
                if (id > highestId) {
                    highestId = id;
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading from file: " + e.getMessage());
        }
        return highestId + 1; // Increment to ensure uniqueness
    }

    public void addCustomer(String cnic, String name, String address, String phone, String customerType, String meterType, String connectionDate) {
        try {
            if (nadraDBManager.countMetersByCNIC(cnic) >= 3) {
                System.out.println("Not Allowed! Maximum 3 meters allowed per CNIC.");
                return;
            }
//            if (!nadraDBManager.isCnicValid(cnic)) {
//                System.out.println("CNIC is either invalid or expired.");
//                return;
//            }
            int customerId = generateUniqueCustomerId();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(CUSTOMERS_FILE, true))) {
                writer.write(String.format("%d,%s,%s,%s,%s,%s,%s,%s,0,\n", customerId, cnic, name, address, phone, customerType, meterType, connectionDate));
                System.out.println("New customer added successfully with Customer ID: " + customerId);
            }
        } catch (IOException e) {
            System.err.println("Error writing to CustomerInfo file: " + e.getMessage());
        }
    }
}
