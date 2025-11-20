/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.assignment2;

/**
 *
 * @author DELL
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import com.mycompany.assignment1.BillingManager;
import com.mycompany.assignment1.CustomerManager;
import com.mycompany.assignment1.TariffManager;
import com.mycompany.assignment1.NadraDBManager;
import com.mycompany.assignment1.EmployeeManager;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.EventObject;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableRowSorter;

public class Assignment2 {

    private static final BillingManager billingManager = new BillingManager();
    private static final CustomerManager customerManager = new CustomerManager();
    private static final TariffManager tariffManager = new TariffManager();
    private static final NadraDBManager nadraDBManager = new NadraDBManager();
    private static final EmployeeManager employeeManager = new EmployeeManager();
    private static final String BILLING_INFO_FILE = "BillingInfo.txt";
    private static final String NADRA_DB_FILE = "NADRADB.txt";
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final String CUSTOMER_FILE = "CustomerInfo.txt";

    public static void main(String[] args) {
        // Create the main frame
        JFrame frame = new JFrame("LESCO Employee Interface <3 <3");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);

        // Create a main panel with grid layout
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(0, 1, 10, 10));

        
        JButton installNewMeterButton = new JButton("Install New Meter");
        JButton addNewBillButton = new JButton("Add New Bill");
        JButton updateBillPaymentStatusButton = new JButton("Update Payment Status of a Bill");
        JButton updateTariffButton = new JButton("Modify Tariff Rates");
        JButton updateTaxButton = new JButton("Modify Tax Information");
        JButton viewSpecificBillButton = new JButton("View Specific Bill");
        JButton reportPaidUnpaidButton = new JButton("Generate Reports on Bill Payments");
        JButton reportExpiringCNICsButton = new JButton("Generate Reports on Expiring CNICs");
        JButton updatePasswordButton = new JButton("Update Employee Password");
        JButton updateCnicExpiryButton = new JButton("Update CNIC Expiry");
        JButton exitButton = new JButton("Exit");

        
        installNewMeterButton.addActionListener(e -> openInstallNewMeterWindow());
        addNewBillButton.addActionListener(e -> openAddNewBillWindow());
        updateBillPaymentStatusButton.addActionListener(e -> openUpdateBillPaymentStatusWindow());
        updateTariffButton.addActionListener(e -> openUpdateTariffWindow());
        updateTaxButton.addActionListener(e -> openUpdateTaxWindow());
        viewSpecificBillButton.addActionListener(e -> openViewSpecificBillWindow());
        reportPaidUnpaidButton.addActionListener(e -> openReportPaidAndUnpaidBillsWindow());
        reportExpiringCNICsButton.addActionListener(e -> openReportExpiringCNICsWindow());
        updatePasswordButton.addActionListener(e -> openUpdatePasswordWindow());
        updateCnicExpiryButton.addActionListener(e -> openUpdateCnicExpiryWindow());
        exitButton.addActionListener(e -> System.exit(0));

        
        panel.add(installNewMeterButton);
        panel.add(addNewBillButton);
        panel.add(updateBillPaymentStatusButton);
        panel.add(updateTariffButton);
        panel.add(updateTaxButton);
        panel.add(viewSpecificBillButton);
        panel.add(reportPaidUnpaidButton);
        panel.add(reportExpiringCNICsButton);
        panel.add(updatePasswordButton);
        panel.add(updateCnicExpiryButton);
        panel.add(exitButton);

        // Add the panel to the frame
        frame.add(panel);
        frame.setVisible(true);
    }

//    private static void openInstallNewMeterWindow() {
//        JFrame installWindow = new JFrame("Install New Meter");
//        installWindow.setSize(400, 300);
//        installWindow.setLayout(new GridLayout(0, 2, 10, 10));
//
//        // Add input fields for customer information
//        JLabel cnicLabel = new JLabel("Enter CNIC:");
//        JTextField cnicField = new JTextField();
//        JLabel nameLabel = new JLabel("Enter Name:");
//        JTextField nameField = new JTextField();
//        JLabel addressLabel = new JLabel("Enter Address:");
//        JTextField addressField = new JTextField();
//        JLabel phoneLabel = new JLabel("Enter Phone Number:");
//        JTextField phoneField = new JTextField();
//        JLabel customerTypeLabel = new JLabel("Enter Customer Type:");
//        JTextField customerTypeField = new JTextField();
//        JLabel meterTypeLabel = new JLabel("Enter Meter Type:");
//        JTextField meterTypeField = new JTextField();
//        JLabel connectionDateLabel = new JLabel("Enter Connection Date (dd/MM/yyyy):");
//        JTextField connectionDateField = new JTextField();
//
//       
//        JButton submitButton = new JButton("Submit");
//        submitButton.addActionListener(e -> {
//            String cnic = cnicField.getText();
//            String name = nameField.getText();
//            String address = addressField.getText();
//            String phone = phoneField.getText();
//            String customerType = customerTypeField.getText();
//            String meterType = meterTypeField.getText();
//            String connectionDate = connectionDateField.getText();
//            customerManager.addCustomer(cnic, name, address, phone, customerType, meterType, connectionDate);
//            JOptionPane.showMessageDialog(installWindow, "New meter installed successfully.");
//        });
//
//       
//        installWindow.add(cnicLabel);
//        installWindow.add(cnicField);
//        installWindow.add(nameLabel);
//        installWindow.add(nameField);
//        installWindow.add(addressLabel);
//        installWindow.add(addressField);
//        installWindow.add(phoneLabel);
//        installWindow.add(phoneField);
//        installWindow.add(customerTypeLabel);
//        installWindow.add(customerTypeField);
//        installWindow.add(meterTypeLabel);
//        installWindow.add(meterTypeField);
//        installWindow.add(connectionDateLabel);
//        installWindow.add(connectionDateField);
//        installWindow.add(new JLabel());  // Empty space
//        installWindow.add(submitButton);
//
//        // Display the window
//        installWindow.setVisible(true);
//    }

    private static void openAddNewBillWindow() {
        JFrame billWindow = new JFrame("Add New Bill");
        billWindow.setSize(300, 200);
        billWindow.setLayout(new GridLayout(0, 2, 10, 10));

        JLabel customerIdLabel = new JLabel("Enter Customer ID:");
        JTextField customerIdField = new JTextField();

        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(e -> {
            int customerId = Integer.parseInt(customerIdField.getText());
            billingManager.addNewBill(customerId);
            JOptionPane.showMessageDialog(billWindow, "Bill added successfully.");
        });

        billWindow.add(customerIdLabel);
        billWindow.add(customerIdField);
        billWindow.add(new JLabel());  // Empty space
        billWindow.add(submitButton);

        billWindow.setVisible(true);
    }

    private static void openUpdateBillPaymentStatusWindow() {
        JFrame updateBillWindow = new JFrame("Update Bill Payment Status");
        updateBillWindow.setSize(300, 200);
        updateBillWindow.setLayout(new GridLayout(0, 2, 10, 10));

        JLabel customerIdLabel = new JLabel("Enter Customer ID:");
        JTextField customerIdField = new JTextField();
        JLabel billingMonthLabel = new JLabel("Enter Billing Month (MM/yyyy):");
        JTextField billingMonthField = new JTextField();
        JLabel statusLabel = new JLabel("Enter New Payment Status (Paid/Unpaid):");
        JTextField statusField = new JTextField();

        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(e -> {
            int customerId = Integer.parseInt(customerIdField.getText());
            String billingMonth = billingMonthField.getText();
            String status = statusField.getText();
            try {
                billingManager.updateBillPaymentStatus(customerId, billingMonth, status);
                JOptionPane.showMessageDialog(updateBillWindow, "Payment status updated successfully.");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(updateBillWindow, "Error: " + ex.getMessage());
            }
        });

        updateBillWindow.add(customerIdLabel);
        updateBillWindow.add(customerIdField);
        updateBillWindow.add(billingMonthLabel);
        updateBillWindow.add(billingMonthField);
        updateBillWindow.add(statusLabel);
        updateBillWindow.add(statusField);
        updateBillWindow.add(new JLabel());  // Empty space
        updateBillWindow.add(submitButton);

        updateBillWindow.setVisible(true);
    }

  private static void openUpdateTariffWindow() {
    JFrame tariffWindow = new JFrame("Modify Tariff Rates");
    tariffWindow.setSize(600, 400);
    tariffWindow.setLayout(new BorderLayout());

    String tariffFilePath = "TariffTaxInfo.txt";  
    DefaultTableModel tableModel = new DefaultTableModel();

    try (BufferedReader reader = new BufferedReader(new FileReader(tariffFilePath))) {
        String line;
        String[] columnNames = {"Meter Type", "Regular Unit Price", "Peak Hour Unit Price", "Tax Percentage"};
        tableModel.setColumnIdentifiers(columnNames);

      
        while ((line = reader.readLine()) != null) {
            String[] rowData = line.split(",");  
            tableModel.addRow(rowData);
        }

    } catch (IOException ex) {
        JOptionPane.showMessageDialog(tariffWindow, "Error reading file: " + ex.getMessage());
        return;
    }

    // Create JTable to display the data
    JTable tariffTable = new JTable(tableModel);
    JScrollPane scrollPane = new JScrollPane(tariffTable);

    
    JButton modifyButton = new JButton("Modify Selected Row");
    modifyButton.addActionListener(e -> {
        int selectedRow = tariffTable.getSelectedRow();
        if (selectedRow >= 0) {
            //  user  selected a valid row for modification
            for (int i = 0; i < tableModel.getColumnCount(); i++) {
                String newValue = JOptionPane.showInputDialog(
                    tariffWindow,
                    "Enter new value for " + tableModel.getColumnName(i),
                    tableModel.getValueAt(selectedRow, i)
                );
                if (newValue != null && !newValue.trim().isEmpty()) {
                    tableModel.setValueAt(newValue, selectedRow, i);
                }
            }

            // Write the modified data back to the file
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(tariffFilePath))) {
                for (int row = 0; row < tableModel.getRowCount(); row++) {
                    StringBuilder lineBuilder = new StringBuilder();
                    for (int col = 0; col < tableModel.getColumnCount(); col++) {
                        lineBuilder.append(tableModel.getValueAt(row, col).toString());
                        if (col < tableModel.getColumnCount() - 1) {
                            lineBuilder.append(",");
                        }
                    }
                    writer.write(lineBuilder.toString());
                    writer.newLine();
                }
                JOptionPane.showMessageDialog(tariffWindow, "Tariff rates updated successfully.");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(tariffWindow, "Error writing to file: " + ex.getMessage());
            }
        } else {
            JOptionPane.showMessageDialog(tariffWindow, "Please select a row to modify.");
        }
    });

    
    tariffWindow.add(scrollPane, BorderLayout.CENTER);
    tariffWindow.add(modifyButton, BorderLayout.SOUTH);

    tariffWindow.setVisible(true);
}

    
    private static void openUpdateTaxWindow() {
        // Since tax and tariff are updated similarly, reuse the tariff update window
        openUpdateTariffWindow();
    }

    // Method to create the "View Specific Bill" window
//    private static void openViewSpecificBillWindow() {
//        JFrame billWindow = new JFrame("View Specific Bill");
//        billWindow.setSize(300, 200);
//        billWindow.setLayout(new GridLayout(0, 2, 10, 10));
//
//        JLabel customerIdLabel = new JLabel("Enter Customer ID:");
//        JTextField customerIdField = new JTextField();
//
//        JButton submitButton = new JButton("Submit");
//        submitButton.addActionListener(e -> {
//            int customerId = Integer.parseInt(customerIdField.getText());
//            try {
//                 billingManager.viewBill(customerId); 
//               // JOptionPane.showMessageDialog(billWindow, "Bill Details: " + billDetails);
//            } catch (IOException ex) {
//                JOptionPane.showMessageDialog(billWindow, "Error: " + ex.getMessage());
//            }
//        });
//
//        billWindow.add(customerIdLabel);
//        billWindow.add(customerIdField);
//        billWindow.add(new JLabel());  // Empty space
//        billWindow.add(submitButton);
//
//        billWindow.setVisible(true);
//    }

//    private static void openReportPaidAndUnpaidBillsWindow() {
//        try {
//            billingManager.reportPaidUnpaidBills();
//            JOptionPane.showMessageDialog(null, "Report generated.");
//        } catch (IOException ex) {
//            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
//        }
//    }
  private static void openReportPaidAndUnpaidBillsWindow() {
   
    double totalPaid = 0.0;
    double totalUnpaid = 0.0;

    try (BufferedReader reader = new BufferedReader(new FileReader("BillingInfo.txt"))) {
        String line;
        while ((line = reader.readLine()) != null) {
            System.out.println("Reading line: " + line);  
            String[] rowData = line.split(",");
            if (rowData.length >= 11) {  
                double amount = 0.0;
                try {
                    amount = Double.parseDouble(rowData[2].trim());  
                    System.out.println("Extracting amount: " + amount);  
                } catch (NumberFormatException nfe) {
                    System.out.println("Error parsing amount: " + rowData[2]);  
                }

                String status = rowData[10].trim();  // Paid/Unpaid status is in the 11th column
                System.out.println("Status: " + status);  

                
                if (status.equalsIgnoreCase("Paid")) {
                    totalPaid += amount;
                    System.out.println("Adding to totalPaid: " + amount);  
                } else if (status.equalsIgnoreCase("Unpaid")) {
                    totalUnpaid += amount;
                    System.out.println("Adding to totalUnpaid: " + amount);  
                }
            } else {
                System.out.println("Skipping invalid line (not enough columns): " + line);  
            }
        }

      
        JOptionPane.showMessageDialog(null, 
                String.format("Total Paid: %.2f\nTotal Unpaid: %.2f", totalPaid, totalUnpaid));

    } catch (IOException ex) {
        JOptionPane.showMessageDialog(null, "Error reading file: " + ex.getMessage());
    }
}

//    private static void openReportExpiringCNICsWindow() {
//        nadraDBManager.reportExpiringCNICs();
//        JOptionPane.showMessageDialog(null, "Report on expiring CNICs generated.");
//    }

    private static void openUpdatePasswordWindow() {
        JFrame passwordWindow = new JFrame("Update Password");
        passwordWindow.setSize(300, 200);
        passwordWindow.setLayout(new GridLayout(0, 2, 10, 10));

        JLabel usernameLabel = new JLabel("Enter Username:");
        JTextField usernameField = new JTextField();
        JLabel oldPasswordLabel = new JLabel("Enter Old Password:");
        JTextField oldPasswordField = new JTextField();
        JLabel newPasswordLabel = new JLabel("Enter New Password:");
        JTextField newPasswordField = new JTextField();

        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(e -> {
            String username = usernameField.getText();
            String oldPassword = oldPasswordField.getText();
            String newPassword = newPasswordField.getText();
            try {
                boolean isUpdated = employeeManager.updateEmployeePassword(username, oldPassword, newPassword);
                if (isUpdated) {
                    JOptionPane.showMessageDialog(passwordWindow, "Password updated successfully.");
                } else {
                    JOptionPane.showMessageDialog(passwordWindow, "Password update failed. Check credentials.");
                }
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(passwordWindow, "Error: " + ex.getMessage());
            }
        });

        passwordWindow.add(usernameLabel);
        passwordWindow.add(usernameField);
        passwordWindow.add(oldPasswordLabel);
        passwordWindow.add(oldPasswordField);
        passwordWindow.add(newPasswordLabel);
        passwordWindow.add(newPasswordField);
        passwordWindow.add(new JLabel());  // Empty space
        passwordWindow.add(submitButton);

        passwordWindow.setVisible(true);
    }

    private static void openUpdateCnicExpiryWindow() {
        JFrame cnicWindow = new JFrame("Update CNIC Expiry");
        cnicWindow.setSize(300, 200);
        cnicWindow.setLayout(new GridLayout(0, 2, 10, 10));

        JLabel cnicLabel = new JLabel("Enter CNIC:");
        JTextField cnicField = new JTextField();
        JLabel customerIdLabel = new JLabel("Enter Customer ID:");
        JTextField customerIdField = new JTextField();
        JLabel expiryDateLabel = new JLabel("Enter New Expiry Date (dd/MM/yyyy):");
        JTextField expiryDateField = new JTextField();

        JButton submitButton = new JButton("Submit");
        submitButton.addActionListener(e -> {
            String cnic = cnicField.getText();
            int customerId = Integer.parseInt(customerIdField.getText());
            String dateString = expiryDateField.getText();
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate newExpiryDate = LocalDate.parse(dateString, formatter);
                nadraDBManager.updateCnicExpiry(cnic, customerId, newExpiryDate);
                JOptionPane.showMessageDialog(cnicWindow, "CNIC expiry updated successfully.");
            } catch (IOException | DateTimeParseException ex) {
                JOptionPane.showMessageDialog(cnicWindow, "Error: " + ex.getMessage());
            }
        });

        cnicWindow.add(cnicLabel);
        cnicWindow.add(cnicField);
        cnicWindow.add(customerIdLabel);
        cnicWindow.add(customerIdField);
        cnicWindow.add(expiryDateLabel);
        cnicWindow.add(expiryDateField);
        cnicWindow.add(new JLabel());  // Empty space
        cnicWindow.add(submitButton);

        cnicWindow.setVisible(true);
    }
   

    // Method to open the "Generate CNIC Expiry Report" window and load data from the NADRADB.txt file
//    private static void openReportExpiringCNICsWindow() {
//        JFrame cnicWindow = new JFrame("Generate CNIC Expiry Report");
//        cnicWindow.setSize(800, 400);  // Adjust the size for the table
//        cnicWindow.setLayout(new BorderLayout());
//
//        // Create table with a DefaultTableModel
//        String[] columns = {"Customer ID", "CNIC", "Name", "Expiry Date", "Update", "Delete"};
//        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
//        JTable table = new JTable(tableModel);
//        JScrollPane tableScrollPane = new JScrollPane(table);
//
//        // Load data from the NADRADB.txt file into the table
//        try {
//            BufferedReader reader = new BufferedReader(new FileReader(NADRA_DB_FILE));
//            String line;
//            while ((line = reader.readLine()) != null) {
//                String[] rowData = line.split(",");  // Assuming the file is comma-separated
//                if (rowData.length == columns.length - 2) {  // Skip the last two columns (Update, Delete)
//                    Object[] data = {rowData[0], rowData[1], rowData[2], rowData[3], "Update", "Delete"};
//                    tableModel.addRow(data);
//                }
//            }
//            reader.close();
//        } catch (IOException e) {
//            JOptionPane.showMessageDialog(cnicWindow, "Error reading NADRADB.txt: " + e.getMessage());
//        }
//
//        // Add update/delete buttons to the table
//        table.getColumn("Update").setCellRenderer(new ButtonRenderer());
//        table.getColumn("Update").setCellEditor(new ButtonEditor(new JCheckBox(), table, tableModel));
//        table.getColumn("Delete").setCellRenderer(new ButtonRenderer());
//        table.getColumn("Delete").setCellEditor(new ButtonEditor(new JCheckBox(), table, tableModel));
//
//        cnicWindow.add(tableScrollPane, BorderLayout.CENTER);
//        cnicWindow.setVisible(true);
//    }
    private static void openReportExpiringCNICsWindow() {
        JFrame cnicWindow = new JFrame("Report Expiring CNICs");
        cnicWindow.setSize(800, 400);  // Adjust the size for the table
        cnicWindow.setLayout(new BorderLayout());

       
        String[] columns = {"CNIC", "Issue Date", "Expiry Date"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);
        JScrollPane tableScrollPane = new JScrollPane(table);

       
        try {
            BufferedReader reader = new BufferedReader(new FileReader(NADRA_DB_FILE));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] rowData = line.split(",");  
                if (rowData.length == 3) {  // Ensure there are exactly three fields per row
                    Object[] data = {rowData[0], rowData[1], rowData[2]};
                    tableModel.addRow(data);
                }
            }
            reader.close();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(cnicWindow, "Error reading NADRADB.txt: " + e.getMessage());
        }

        // Add a custom cell renderer to highlight rows where the CNIC is about to expire
        table.setDefaultRenderer(Object.class, new ExpiringCNICRenderer());

        cnicWindow.add(tableScrollPane, BorderLayout.CENTER);
        cnicWindow.setVisible(true);
    }

    // Custom cell renderer to highlight rows with expiring CNICs
    static class ExpiringCNICRenderer extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            Component cell = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            // Get the expiry date from the table (in column 2)
            String expiryDateStr = (String) table.getValueAt(row, 2);
            LocalDate expiryDate = LocalDate.parse(expiryDateStr, formatter);
            LocalDate currentDate = LocalDate.now();

            
            long daysUntilExpiry = ChronoUnit.DAYS.between(currentDate, expiryDate);

            
            if (daysUntilExpiry <= 30 && daysUntilExpiry >= 0) {
                cell.setBackground(Color.YELLOW);  
            } else {
                cell.setBackground(Color.WHITE);  
            }

            return cell;
        }
    }
private static void openViewSpecificBillWindow() {
    JFrame billWindow = new JFrame("View Specific Bill");
    billWindow.setSize(800, 400);  
    billWindow.setLayout(new BorderLayout());
    String[] columns = {"Customer ID", "Month", "Bill Amount", "Status", "Update", "Delete"};
    DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
    JTable table = new JTable(tableModel);
    JScrollPane tableScrollPane = new JScrollPane(table);
    LocalDate currentDate = LocalDate.now();
    LocalDate lastAllowedMonth = currentDate.minusMonths(1);  // The previous month

    try (BufferedReader reader = new BufferedReader(new FileReader(BILLING_INFO_FILE))) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] rowData = line.split(",");  
            if (rowData.length >= 11) {
                String monthString = rowData[1];  // Extract the month
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/yyyy");
                LocalDate billMonth = YearMonth.parse(monthString, formatter).atEndOfMonth();

                // If the bill month is earlier than the last allowed month, disable update and delete
                boolean editable = !billMonth.isBefore(lastAllowedMonth);
                Object[] data = {rowData[0], rowData[1], rowData[2], rowData[10], editable ? "Update" : "Locked", editable ? "Delete" : "Locked"};
                tableModel.addRow(data);
            }
        }
    } catch (IOException e) {
        JOptionPane.showMessageDialog(billWindow, "Error reading BillingInfo.txt: " + e.getMessage());
    }

    //
    table.getColumn("Update").setCellRenderer(new ButtonRenderer());
    table.getColumn("Update").setCellEditor(new ButtonEditor(new JCheckBox(), table, tableModel) {
        @Override
        public boolean isCellEditable(EventObject e) {
            int row = table.getSelectedRow();
            String status = (String) table.getValueAt(row, 4);  // "Update" or "Locked"
            return status.equals("Update");
        }
    });

    table.getColumn("Delete").setCellRenderer(new ButtonRenderer());
    table.getColumn("Delete").setCellEditor(new ButtonEditor(new JCheckBox(), table, tableModel) {
        @Override
        public boolean isCellEditable(EventObject e) {
            int row = table.getSelectedRow();
            String status = (String) table.getValueAt(row, 5);  // "Delete" or "Locked"
            return status.equals("Delete");
        }
    });

    billWindow.add(tableScrollPane, BorderLayout.CENTER);
    billWindow.setVisible(true);
}

// ButtonRenderer for displaying buttons in table cells
static class ButtonRenderer extends JButton implements TableCellRenderer {
    public ButtonRenderer() {
        setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        setText((value == null) ? "" : value.toString());
        return this;
    }
}


   
    private static void openInstallNewMeterWindow() {
        JFrame installWindow = new JFrame("Install New Meter");
        installWindow.setSize(800, 500);  
        installWindow.setLayout(new BorderLayout());

        String[] columns = {"Customer ID", "CNIC", "Name", "Address", "Phone", "Customer Type", "Meter Type", "Connection Date"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0);
        JTable table = new JTable(tableModel);
        JScrollPane tableScrollPane = new JScrollPane(table);

        // Add a row sorter to the table for filtering
        TableRowSorter<DefaultTableModel> rowSorter = new TableRowSorter<>(tableModel);
        table.setRowSorter(rowSorter);

        // Create search bar
        JLabel searchLabel = new JLabel("Search:");
        JTextField searchField = new JTextField(20);

        // Add key listener to filter the table as text is typed in the search field
        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String searchText = searchField.getText();
                if (searchText.trim().length() == 0) {
                    rowSorter.setRowFilter(null);  // No filter if search is empty
                } else {
                    rowSorter.setRowFilter(RowFilter.regexFilter("(?i)" + searchText));  // Filter rows by search term
                }
            }
        });

        // Create top panel for search bar
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);

        loadCustomerDataFromFile(tableModel);

        JButton addButton = new JButton("Add New Customer");
        addButton.addActionListener(e -> {
            
            String cnic = JOptionPane.showInputDialog(installWindow, "Enter CNIC:");
            if (cnic == null || cnic.trim().isEmpty()) return;

            String name = JOptionPane.showInputDialog(installWindow, "Enter Name:");
            if (name == null || name.trim().isEmpty()) return;

            String address = JOptionPane.showInputDialog(installWindow, "Enter Address:");
            if (address == null || address.trim().isEmpty()) return;

            String phone = JOptionPane.showInputDialog(installWindow, "Enter Phone Number:");
            if (phone == null || phone.trim().isEmpty()) return;

            String customerType = JOptionPane.showInputDialog(installWindow, "Enter Customer Type (Domestic/Commercial):");
            if (customerType == null || customerType.trim().isEmpty()) return;

            String meterType = JOptionPane.showInputDialog(installWindow, "Enter Meter Type (Single Phase/Three Phase):");
            if (meterType == null || meterType.trim().isEmpty()) return;

            String connectionDate = JOptionPane.showInputDialog(installWindow, "Enter Connection Date (dd/MM/yyyy):");
            if (connectionDate == null || connectionDate.trim().isEmpty()) return;

            // Append new customer data to the file and add to table
            addCustomerToFileAndTable(cnic, name, address, phone, customerType, meterType, connectionDate, tableModel);
        });

        
        JButton deleteButton = new JButton("Delete Selected Row");
        deleteButton.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                tableModel.removeRow(table.convertRowIndexToModel(selectedRow));  // Remove from the table
                updateFileFromTable(tableModel);  // Update the file after removing the row
            } else {
                JOptionPane.showMessageDialog(installWindow, "Please select a row to delete.");
            }
        });

        // Add input panel and buttons to the window
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);

        installWindow.add(searchPanel, BorderLayout.NORTH);  // Add search bar to the top
        installWindow.add(tableScrollPane, BorderLayout.CENTER);  // Add the table in the center
        installWindow.add(buttonPanel, BorderLayout.SOUTH);  // Add buttons to the bottom

        installWindow.setVisible(true);
    }

    //  load customer data from file into table modeL
    private static void loadCustomerDataFromFile(DefaultTableModel tableModel) {
        try (BufferedReader reader = new BufferedReader(new FileReader(CUSTOMER_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] rowData = line.split(",");  
                if (rowData.length == 8) {  
                    Object[] data = {rowData[0], rowData[1], rowData[2], rowData[3], rowData[4], rowData[5], rowData[6], rowData[7]};
                    tableModel.addRow(data);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // add a new customer to the file and table
    private static void addCustomerToFileAndTable(String cnic, String name, String address, String phone, String customerType, String meterType, String connectionDate, DefaultTableModel tableModel) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CUSTOMER_FILE, true))) {
            String newCustomer = String.format("%s,%s,%s,%s,%s,%s,%s,%s", 
                            tableModel.getRowCount() + 1001, cnic, name, address, phone, customerType, meterType, connectionDate);
            writer.write(newCustomer);
            writer.newLine();
            writer.flush();

            // Add the new customer to the table
            tableModel.addRow(new Object[]{tableModel.getRowCount() + 1001, cnic, name, address, phone, customerType, meterType, connectionDate});
            JOptionPane.showMessageDialog(null, "New customer added successfully.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error writing to file: " + ex.getMessage());
        }
    }

    // update the file after table changes (delete or update)
    private static void updateFileFromTable(DefaultTableModel tableModel) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(CUSTOMER_FILE))) {
            for (int i = 0; i < tableModel.getRowCount(); i++) {
                String rowData = String.format("%s,%s,%s,%s,%s,%s,%s,%s",
                        tableModel.getValueAt(i, 0), tableModel.getValueAt(i, 1),
                        tableModel.getValueAt(i, 2), tableModel.getValueAt(i, 3),
                        tableModel.getValueAt(i, 4), tableModel.getValueAt(i, 5),
                        tableModel.getValueAt(i, 6), tableModel.getValueAt(i, 7));
                writer.write(rowData);
                writer.newLine();
            }
            writer.flush();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Error updating file: " + ex.getMessage());
        }
    }

    // ButtonEditor for handling button clicks in table cells
    static class ButtonEditor extends DefaultCellEditor {
        protected JButton button;
        private String label;
        private boolean isPushed;
        private final JTable table;
        private final DefaultTableModel tableModel;

        public ButtonEditor(JCheckBox checkBox, JTable table, DefaultTableModel tableModel) {
            super(checkBox);
            this.table = table;
            this.tableModel = tableModel;
            button = new JButton();
            button.setOpaque(true);
            button.addActionListener(e -> fireEditingStopped());
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            label = (value == null) ? "" : value.toString();
            button.setText(label);
            isPushed = true;
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            if (isPushed) {
                int row = table.getSelectedRow();
                String action = label;

                if (action.equals("Delete")) {
            
                    int response = JOptionPane.showConfirmDialog(button, "Are you sure you want to delete this row?");
                    if (response == JOptionPane.YES_OPTION) {
                        tableModel.removeRow(row);  // Remove row from the table
                    }

                } else if (action.equals("Update")) {
                    String newValue = JOptionPane.showInputDialog(button, "Enter new value for the selected row:");
                    if (newValue != null && !newValue.trim().isEmpty()) {
                        table.setValueAt(newValue, row, 2);  // Assuming column 2 is the "Bill Amount"
                    }
                }
            }
            isPushed = false;
            return label;
        }

        public boolean stopCellEditing() {
            isPushed = false;
            return super.stopCellEditing();
        }

        protected void fireEditingStopped() {
            super.fireEditingStopped();
        }
    }
  
    
}
