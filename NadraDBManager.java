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
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;


public class NadraDBManager {
    private static final String NADRA_DB_FILE = "NADRADB.txt";
      private static final String CUSTOMERS_FILE = "CustomerInfo.txt";

    public boolean isCnicValid(String cnic) {
        try (BufferedReader reader = new BufferedReader(new FileReader(NADRA_DB_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] details = line.split(",");
                if (details[0].equals(cnic)) {
                    LocalDate expiryDate = LocalDate.parse(details[2], DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                    return !LocalDate.now().isAfter(expiryDate);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading from file: " + e.getMessage());
        }
        return false;
    }

    public int countMetersByCNIC(String cnic) {
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader("CustomerInfo.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] details = line.split(",");
                if (details[1].equals(cnic)) {
                    count++;
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading from file: " + e.getMessage());
        }
        return count;
    }
     public void updateCnicExpiry(String cnic, int customerId, LocalDate newExpiryDate) throws IOException {
        File inputFile = new File(NADRA_DB_FILE);
        // Create a temporary file in the same directory as the input file
        File tempFile = File.createTempFile("tempNADRADB", ".txt", inputFile.getParentFile());

        boolean updated = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String[] details = line.split(",");
                if (details[0].equals(cnic) && Integer.parseInt(details[1]) == customerId) {
                    details[2] = newExpiryDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                    updated = true;
                }
                writer.write(String.join(",", details) + System.lineSeparator());
            }
        }

        if (updated) {
            // Replace the old file with the updated file if changes were made
            Path sourcePath = tempFile.toPath();
            Path targetPath = inputFile.toPath();
            Files.move(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("CNIC expiry date updated successfully.");
        } else {
            System.out.println("CNIC not found for update.");
            // Delete the temporary file if no update was necessary
            tempFile.delete();
        }
     }
      
//   public void reportExpiringCNICs()
     //{
//    LocalDate today = LocalDate.now();
//    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//
//    try (BufferedReader reader = new BufferedReader(new FileReader(NADRA_DB_FILE))) {
//        String line;
//
//        while ((line = reader.readLine()) != null) {
//            String[] details = line.split(",");
//            if (details.length >= 3) {
//                String cnic = details[0];
//                LocalDate expiryDate = LocalDate.parse(details[2], formatter);
//
//                long daysUntilExpiry = ChronoUnit.DAYS.between(today, expiryDate);
//                if (daysUntilExpiry >= 0 && daysUntilExpiry <= 30) {
//                    System.out.println("CNIC " + cnic + " is expiring soon on " + details[2] + " (" + daysUntilExpiry + " days left)");
//                }
//            }
//        }
//    } catch (IOException e) {
//        System.err.println("Failed to read from NADRA DB file: " + e.getMessage());
//    } catch (Exception e) {
//        System.err.println("An error occurred while processing the data: " + e.getMessage());
//    }
//}
public void reportExpiringCNICs() {
    LocalDate today = LocalDate.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    try (BufferedReader reader = new BufferedReader(new FileReader(NADRA_DB_FILE))) {
        String line;

        while ((line = reader.readLine()) != null) {
            String[] details = line.split(",");
            if (details.length >= 3) {
                String cnic = details[0];
                LocalDate expiryDate = LocalDate.parse(details[2], formatter);

                long daysUntilExpiry = ChronoUnit.DAYS.between(today, expiryDate);
                if (daysUntilExpiry >= 0 && daysUntilExpiry <= 30) {
                    System.out.println("CNIC " + cnic + " with expiry date " + details[2] + " is expiring in " + daysUntilExpiry + " day(s).");
                }
            }
        }
    } catch (FileNotFoundException e) {
        System.err.println("NADRA database file not found: " + e.getMessage());
    } catch (IOException e) {
        System.err.println("Error reading from NADRA database file: " + e.getMessage());
    } catch (DateTimeParseException e) {
        System.err.println("Error parsing date from CNIC details: " + e.getMessage());
    }
}



}
