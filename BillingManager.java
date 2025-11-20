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
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;


public class BillingManager {
    
   private static final String BILLING_INFO_FILE = "BillingInfo.txt";
    private static final String CUSTOMERS_FILE = "CustomerInfo.txt";
    private final TariffManager tariffManager = new TariffManager();
    private final CustomerManager customerManager = new CustomerManager();

    public void addNewBill(int customerId) {
    String[] customerDetails = customerManager.findCustomer(customerId);
   // if (customerDetails == null || customerDetails.length < 10) {  // Ensuring there are enough details
     //   System.out.println("Customer not found or incomplete data.");
       // return;
    //}

    try {
        LocalDate today = LocalDate.now();
        String billingMonth = today.format(DateTimeFormatter.ofPattern("MM/yyyy"));
        String entryDate = today.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        LocalDate dueDate = today.plusDays(7);
        String dueDateString = dueDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        // Safe parsing of integers with logging
        int currentReadingRegular = safeParseInt(customerDetails[8], "Current Reading Regular");
        int currentReadingPeak = customerDetails.length > 9 ? safeParseInt(customerDetails[9], "Current Reading Peak") : 0;

        String[] tariffDetails = tariffManager.getTariffDetails(customerDetails[6]);
        double costOfElectricity = calculateElectricityCost(currentReadingRegular, currentReadingPeak, tariffDetails);
        double taxAmount = costOfElectricity * (Double.parseDouble(tariffDetails[2]) / 100);
        double fixedCharges = Double.parseDouble(tariffDetails[3]);
        double totalBillingAmount = costOfElectricity + taxAmount + fixedCharges;
        System.out.println("hello");
//        try (BufferedWriter writer = new BufferedWriter(new FileWriter(BILLING_INFO_FILE, true))) 
//        {
 BufferedWriter writer = new BufferedWriter(new FileWriter(BILLING_INFO_FILE, true));
            writer.write(String.format("%d,%s,%d,%d,%s,%.2f,%.2f,%.2f,%.2f,%s,Unpaid\n",
                                       customerId, billingMonth, currentReadingRegular, currentReadingPeak, entryDate, costOfElectricity, taxAmount, fixedCharges, totalBillingAmount, dueDateString));
//        }
    } 
    
    catch (IOException e) {
        System.err.println("Error writing to file: " + e.getMessage());
    }
}

private int safeParseInt(String value, String fieldName) {
    try {
        return Integer.parseInt(value.trim());
    } catch (NumberFormatException e) {
        System.err.println("Failed to parse integer for " + fieldName + " with value: '" + value + "'");
        return 0; // return a default value or handle it according to your requirements
    }
}

    private double calculateElectricityCost(int currentReadingRegular, int currentReadingPeak, String[] tariffDetails) {
        int regularUnitPrice = Integer.parseInt(tariffDetails[1]);
        int peakUnitPrice = tariffDetails.length > 2 && !tariffDetails[2].isEmpty() ? Integer.parseInt(tariffDetails[2]) : 0;

        double regularCost = currentReadingRegular * regularUnitPrice;
        double peakCost = currentReadingPeak * peakUnitPrice;
        

        return regularCost + peakCost;
    }

    public void viewBill(int customerId) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(BILLING_INFO_FILE))) {
            String line;
            boolean found = false;
            while ((line = reader.readLine()) != null) {
                String[] details = line.split(",");
                if (Integer.parseInt(details[0]) == customerId) {
                    System.out.println(Arrays.toString(details));
                    found = true;
                }
            }
            if (!found) {
                System.out.println("No bill found for Customer ID: " + customerId);
            }
        }
        
    }

    public void reportPaidUnpaidBills() throws IOException {
        double totalPaid = 0.0, totalUnpaid = 0.0;
        try (BufferedReader reader = new BufferedReader(new FileReader(BILLING_INFO_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] details = line.split(",");
                double amount = Double.parseDouble(details[8]); // Assuming total bill amount is at index 8
                if (details[10].equalsIgnoreCase("Paid")) {
                    totalPaid += amount;
                } else if (details[10].equalsIgnoreCase("Unpaid")) {
                    totalUnpaid += amount;
                }
            }
        }
        System.out.println("Total Paid Bills: " + totalPaid);
        System.out.println("Total Unpaid Bills: " + totalUnpaid);
    }

   public void updateBillPaymentStatus(int customerId, String billingMonth, String newStatus) throws IOException {
        File inputFile = new File(BILLING_INFO_FILE);
        File tempFile = File.createTempFile("billing", ".tmp", inputFile.getParentFile());  // Create a temporary file

        boolean updated = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] details = line.split(",");
                if (Integer.parseInt(details[0]) == customerId && details[1].equals(billingMonth)) {
                    if (!details[10].equals(newStatus)) {  // Only update if the status is different
                        details[10] = newStatus;
                        updated = true;
                    }
                }
                writer.write(String.join(",", details) + System.lineSeparator());
            }
        }

        if (updated) {
            // Move the temporary file to replace the old one, effectively updating the file
            Path sourcePath = tempFile.toPath();
            Path targetPath = inputFile.toPath();
            Files.move(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Billing status updated successfully.");
        } else {
            // Delete the temp file if no update was made
            tempFile.delete();
            System.out.println("Billing record not found or already updated.");
        }
    }
}