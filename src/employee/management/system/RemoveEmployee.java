package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class RemoveEmployee extends JFrame implements ActionListener {
    private JComboBox<String> comboEMPID;
    private JButton delete, back;
    private JLabel textName, textPhone, textEmail;

    // Constructor
    public RemoveEmployee() {
        setTitle("Employee Management System - Remove Employee");
        setSize(800, 450); // Window size
        setLocationRelativeTo(null); // Center the frame on screen
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Heading Label
        JLabel heading = new JLabel("Remove Employee");
        heading.setFont(new Font("Tahoma", Font.BOLD, 22));
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0)); // Spacing

        // Form Panel
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10)); // Rows, columns, hgap, vgap
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 100, 10, 100)); // Padding

        // Employee ID
        JLabel labelEMPID = new JLabel("Employee ID:");
        labelEMPID.setFont(new Font("Tahoma", Font.PLAIN, 16));
        comboEMPID = new JComboBox<>();
        comboEMPID.addItem("Select Employee ID");
        loadEmployeeIDs(); // Populate combo box
        comboEMPID.addActionListener(e -> updateEmployeeDetails());

        // Name
        JLabel labelName = new JLabel("Name:");
        labelName.setFont(new Font("Tahoma", Font.PLAIN, 16));
        textName = new JLabel();

        // Phone
        JLabel labelPhone = new JLabel("Phone:");
        labelPhone.setFont(new Font("Tahoma", Font.PLAIN, 16));
        textPhone = new JLabel();

        // Email
        JLabel labelEmail = new JLabel("Email:");
        labelEmail.setFont(new Font("Tahoma", Font.PLAIN, 16));
        textEmail = new JLabel();

        // Adding components to form panel
        formPanel.add(labelEMPID);
        formPanel.add(comboEMPID);
        formPanel.add(labelName);
        formPanel.add(textName);
        formPanel.add(labelPhone);
        formPanel.add(textPhone);
        formPanel.add(labelEmail);
        formPanel.add(textEmail);

        // Button Panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10)); // Center aligned
        delete = new JButton("Delete");
        delete.setBackground(Color.RED);
        delete.setForeground(Color.WHITE);
        delete.setFont(new Font("Tahoma", Font.BOLD, 14));
        delete.addActionListener(this);

        back = new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setFont(new Font("Tahoma", Font.BOLD, 14));
        back.addActionListener(this);

        buttonPanel.add(delete);
        buttonPanel.add(back);

        // Main Layout
        setLayout(new BorderLayout(10, 10));
        add(heading, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    // Method to load employee IDs into combo box
    private void loadEmployeeIDs() {
        try {
            conn c = new conn();
            Statement stmt = c.connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT empId FROM employee");
            while (rs.next()) {
                comboEMPID.addItem(rs.getString("empId"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading employee IDs.");
            e.printStackTrace();
        }
    }

    // Method to update employee details based on selected ID
    private void updateEmployeeDetails() {
        String selectedID = (String) comboEMPID.getSelectedItem();
        if (selectedID == null || selectedID.equals("Select Employee ID")) {
            textName.setText("");
            textPhone.setText("");
            textEmail.setText("");
            return;
        }
        try {
            conn c = new conn();
            Statement stmt = c.connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM employee WHERE empId = '" + selectedID + "'");
            if (rs.next()) {
                textName.setText(rs.getString("name"));
                textPhone.setText(rs.getString("phone"));
                textEmail.setText(rs.getString("email"));
            } else {
                textName.setText("");
                textPhone.setText("");
                textEmail.setText("");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading employee details.");
            e.printStackTrace();
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == delete) {
            String selectedID = (String) comboEMPID.getSelectedItem();
            if (selectedID == null || selectedID.equals("Select Employee ID")) {
                JOptionPane.showMessageDialog(this, "Please select a valid Employee ID.");
                return;
            }
            try {
                conn c = new conn();
                Statement stmt = c.connection.createStatement();
                String query = "DELETE FROM employee WHERE empId = '" + selectedID + "'";
                stmt.executeUpdate(query);
                JOptionPane.showMessageDialog(this, "Employee deleted successfully.");
                comboEMPID.removeItem(selectedID);
                updateEmployeeDetails(); // Clear fields
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error deleting employee.");
                ex.printStackTrace();
            }
        } else if (e.getSource() == back) {
            setVisible(false);
            new Main_class(); // Navigate to main menu
        }
    }

    public static void main(String[] args) {
        new RemoveEmployee();
    }
}
