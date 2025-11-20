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
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class EmployeeManager {
    private static final String EMPLOYEES_FILE = "EmployeesData.txt";

    public boolean updateEmployeePassword(String username, String oldPassword, String newPassword) throws IOException {
        File inputFile = new File(EMPLOYEES_FILE);
        File tempFile = File.createTempFile("employees", ".tmp", inputFile.getParentFile());

        boolean updated = false;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {

            String currentLine;

            while ((currentLine = reader.readLine()) != null) {
                String[] details = currentLine.split(",");
                if (details[0].equals(username) && details[1].equals(oldPassword)) {
                    details[1] = newPassword;  // Update the password
                    updated = true;
                }
                writer.write(String.join(",", details) + System.lineSeparator());
            }
        }

        if (updated) {
            // Replace the old file with the updated file
            Path sourcePath = tempFile.toPath();
            Path targetPath = inputFile.toPath();
            Files.move(sourcePath, targetPath, StandardCopyOption.REPLACE_EXISTING);
        } else {
            // Delete the temp file if no update was made
            tempFile.delete();
        }

        return updated;
    }
}