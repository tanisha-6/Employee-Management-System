// connecting DbUtils jar file from library or there will be error

package employee.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class View_Employee extends JFrame implements ActionListener {

    JTable table;
    JComboBox<String> comboBoxEMP;
    JButton searchbtn, print, update, back;

    View_Employee() {
        // Set up the frame properties
        setTitle("Employee Management System");
        getContentPane().setBackground(new Color(245, 245, 245));  
        setLayout(new BorderLayout(10, 5));  // Set gap between sections for a cleaner layout

        // Create top panel with search option (search section)
        JPanel topPanel = new JPanel();
        topPanel.setBackground(new Color(220, 220, 220));  
        topPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);  // Increase space between components for better spacing

        // Label for search
        JLabel search = new JLabel("Search by Employee Id:");
        search.setForeground(Color.DARK_GRAY);  // Dark gray text for contrast
        search.setFont(new Font("Arial", Font.BOLD, 16));  // Bold label font
        gbc.gridx = 0;  // Column 0
        gbc.gridy = 0;  // Row 0
        gbc.anchor = GridBagConstraints.WEST;
        topPanel.add(search, gbc);

        // ComboBox for employee id (search field)
        comboBoxEMP = new JComboBox<>();
        comboBoxEMP.setPreferredSize(new Dimension(250, 30));  // Adjusted size of the comboBox
        comboBoxEMP.setFont(new Font("Arial", Font.PLAIN, 14));  // Set font for readability
        comboBoxEMP.addItem("");  // Add an empty item at the start

        // Fetch employee id and populate the dropdown
        try {
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM employee");
            while (resultSet.next()) {
                comboBoxEMP.addItem(resultSet.getString("empId"));  
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        gbc.gridx = 1;  // Column 1
        gbc.gridy = 0;  // Row 0
        topPanel.add(comboBoxEMP, gbc);

        // Search button
        searchbtn = new JButton("Search");
        styleButton(searchbtn);
        gbc.gridx = 2;  // Column 2
        gbc.gridy = 0;  // Row 0
        topPanel.add(searchbtn, gbc);

        add(topPanel, BorderLayout.NORTH);

        // Create bottom panel for the buttons (print, update, back)
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 2));  // Reduced vertical padding for buttons
        buttonPanel.setBackground(new Color(245, 245, 245));  // Background color for buttons

        // Buttons
        print = new JButton("Print");
        update = new JButton("Update");
        back = new JButton("Back");
        styleButton(print);
        styleButton(update);
        styleButton(back);

        buttonPanel.add(print);
        buttonPanel.add(update);
        buttonPanel.add(back);

        // Add button panel below the top panel
        add(buttonPanel, BorderLayout.CENTER);

        // Table for displaying employee data
        table = new JTable();
        table.setRowHeight(50);  // Increase row height for better readability
        try {
            conn c = new conn();
            ResultSet resultSet = c.statement.executeQuery("SELECT * FROM employee");
            table.setModel(DbUtils.resultSetToTableModel(resultSet));
        } catch (Exception e) {
            e.printStackTrace();
        }

        JScrollPane jp = new JScrollPane(table);
        jp.setPreferredSize(new Dimension(850, 400));  // Increase the size of the table scroll pane
        add(jp, BorderLayout.SOUTH);

        // Set up the frame size and location
        setSize(900, 600);  // Increased the frame size to accommodate all components
        setLocation(300, 100);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
        setLocationRelativeTo(null);
    }

    // Utility method to style buttons consistently
    private void styleButton(JButton button) {
        button.setBackground(new Color(0, 122, 204));  // Blue background
        button.setForeground(Color.WHITE);  // White text for contrast
        button.setFont(new Font("Arial", Font.PLAIN, 14));  // Button font
        button.setPreferredSize(new Dimension(150, 35));  // Button size
        button.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == searchbtn) {  // Search button action
            String query = "SELECT * FROM employee WHERE empId = '" + comboBoxEMP.getSelectedItem() + "'";
            try {
                conn c = new conn();
                ResultSet resultSet = c.statement.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));
            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (e.getSource() == print) {  // Print button action
            try {
                table.print();
            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (e.getSource() == update) {  // Update button action
            setVisible(false);
            new UpdateEmployee((String) comboBoxEMP.getSelectedItem());
        } else {  // Back button action
            setVisible(false);
            new Main_class();
        }
    }

    public static void main(String[] args) {
        new View_Employee();
    }
}