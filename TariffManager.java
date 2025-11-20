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
import java.util.*;

public class TariffManager {
    private static final String TARIFF_TAX_INFO_FILE = "TariffTaxInfo.txt";
public String[] getTariffDetails(String meterType) {
        try (BufferedReader reader = new BufferedReader(new FileReader(TARIFF_TAX_INFO_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] details = line.split(",");
                if (details[0].equalsIgnoreCase(meterType)) {
                    return details;
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading from file: " + e.getMessage());
        }
        return null;
    }
    public List<String[]> readTariffInfo() throws IOException {
        List<String[]> tariffs = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(TARIFF_TAX_INFO_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                tariffs.add(line.split(","));
            }
        }
        return tariffs;
    }

    public void updateTariffInfo(List<String[]> updatedTariffs) throws IOException {
        if (updatedTariffs.size() != 4) {
            throw new IllegalArgumentException("There must exactly be four rows of data.");
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(TARIFF_TAX_INFO_FILE, false))) {
            for (String[] tariff : updatedTariffs) {
                writer.write(String.join(",", tariff) + "\n");
            }
        }
    }
}