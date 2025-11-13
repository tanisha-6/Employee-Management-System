//follow steps from conn file for connecting jar file for DateChooser from library or there will be error

package employee.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class AddEmployee extends JFrame implements ActionListener {
    
    Random ran = new Random();
    int number = ran.nextInt(999999); // Random number for ID
    JTextField tname, tfname, taddress, tphone, taadhar, temail, tsalary, tdesignation; // Fields
    JLabel tempid;
    JDateChooser tdob; // Date picker
    JButton add, back;
    JComboBox<String> genderComboBox, departmentComboBox; // Gender and Department ComboBoxes

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == add) {
            // Collecting data from text fields and combo boxes
            String name = tname.getText();  // Full Name
            String fname = tfname.getText();  // Father's Name
            String dob = ((JTextField) tdob.getDateEditor().getUiComponent()).getText();  // Date of Birth
            String gender = (String) genderComboBox.getSelectedItem();  // Gender
            String department = (String) departmentComboBox.getSelectedItem();  // Department
            String designation = tdesignation.getText();  // Designation
            String salary = tsalary.getText();  // Salary
            String phone = tphone.getText();  // Phone
            String email = temail.getText();  // Email
            String address = taddress.getText();  // Address
            String aadhar = taadhar.getText();  // Aadhar Number
            String empID = tempid.getText();  // Employee ID

            try {
                // Creating connection and executing the query to insert data into the database
                conn c = new conn();
                String query = "INSERT INTO employee (name, fname, dob, gender, department, designation, salary, phone, email, address, aadhar, empID) "
                             + "VALUES ('"+ name +"',  '"+ fname +"',  '"+ dob +"',  '"+ gender +"',  '"+ department +"',  '"
                             + designation +"',  '"+ salary +"',  '"+ phone +"',  '"+ email +"',  '"+ address +"',  '"+ aadhar +"',  '"+ empID +"')";
                c.statement.executeUpdate(query);//data will be inserted
                JOptionPane.showMessageDialog(null, "Details added successfully");
                setVisible(false);  // Close the form
                new Main_class();  // Redirect to the main class
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        } else {
            setVisible(false);  // Close the form if back button is pressed
            new Main_class();  // Redirect to the main class
        }
    }

    AddEmployee() {
        getContentPane().setBackground(new Color(245, 245, 245));

        // Heading Label
        JLabel heading = new JLabel("Add Employee Details");
        heading.setBounds(320, 20, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD, 28));
        heading.setForeground(new Color(54, 54, 54));
        add(heading);

        // Employee Name Label & Field
        JLabel name = new JLabel("Full Name:");
        name.setBounds(50, 100, 150, 30);
        name.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        add(name);

        tname = new JTextField();
        tname.setBounds(200, 100, 200, 30);
        tname.setBackground(Color.WHITE);
        add(tname);

        // Father's Name
        JLabel fname = new JLabel("Father's Name:");
        fname.setBounds(450, 100, 150, 30);
        fname.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        add(fname);

        tfname = new JTextField();
        tfname.setBounds(600, 100, 200, 30);
        tfname.setBackground(Color.WHITE);
        add(tfname);

        // Date of Birth
        JLabel dob = new JLabel("Date of Birth:");
        dob.setBounds(50, 150, 150, 30);
        dob.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        add(dob);

        tdob = new JDateChooser(); // Calendar component
        tdob.setBounds(200, 150, 200, 30);
        tdob.setBackground(Color.WHITE);
        add(tdob);

        // Gender
        JLabel gender = new JLabel("Gender:");
        gender.setBounds(450, 150, 150, 30);
        gender.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        add(gender);

        // Gender ComboBox
        String[] genderOptions = {"Male", "Female", "Other"};
        genderComboBox = new JComboBox<>(genderOptions);
        genderComboBox.setBounds(600, 150, 200, 30);
        genderComboBox.setBackground(new Color(235, 235, 235));
        add(genderComboBox);

        // Department
        JLabel department = new JLabel("Department:");
        department.setBounds(50, 200, 150, 30);
        department.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        add(department);

        // Department ComboBox
        String[] departments = {"HR", "Finance", "Engineering", "Marketing", "Sales", "Operations"};
        departmentComboBox = new JComboBox<>(departments);
        departmentComboBox.setBounds(200, 200, 200, 30);
        departmentComboBox.setBackground(new Color(235, 235, 235));
        add(departmentComboBox);

        // Designation
        JLabel designation = new JLabel("Designation:");
        designation.setBounds(450, 200, 150, 30);
        designation.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        add(designation);

        tdesignation = new JTextField();
        tdesignation.setBounds(600, 200, 200, 30);
        tdesignation.setBackground(Color.WHITE);
        add(tdesignation);

        // Salary
        JLabel salary = new JLabel("Salary (INR):");
        salary.setBounds(50, 250, 150, 30);
        salary.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        add(salary);

        tsalary = new JTextField();
        tsalary.setBounds(200, 250, 200, 30);
        tsalary.setBackground(Color.WHITE);
        add(tsalary);

        // Contact Details Section (Phone and Email)
        JLabel phone = new JLabel("Phone:");
        phone.setBounds(50, 300, 150, 30);
        phone.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        add(phone);

        tphone = new JTextField();
        tphone.setBounds(200, 300, 200, 30);
        tphone.setBackground(Color.WHITE);
        add(tphone);

        JLabel email = new JLabel("Email:");
        email.setBounds(450, 300, 150, 30);
        email.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        add(email);

        temail = new JTextField();
        temail.setBounds(600, 300, 200, 30);
        temail.setBackground(Color.WHITE);
        add(temail);

        // Address Section
        JLabel address = new JLabel("Address:");
        address.setBounds(50, 350, 150, 30);
        address.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        add(address);

        taddress = new JTextField();
        taddress.setBounds(200, 350, 600, 30);  // Extended width for address field
        taddress.setBackground(Color.WHITE);
        add(taddress);

        // Aadhar Number
        JLabel aadhar = new JLabel("Aadhar Number:");
        aadhar.setBounds(50, 400, 150, 30);
        aadhar.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        add(aadhar);

        taadhar = new JTextField();
        taadhar.setBounds(200, 400, 200, 30);
        taadhar.setBackground(Color.WHITE);
        add(taadhar);

        // Employee ID (Generated)
        JLabel empid = new JLabel("Employee ID:");
        empid.setBounds(450, 400, 150, 30);
        empid.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        add(empid);

        tempid = new JLabel("" + number); // 'number' is generated elsewhere
        tempid.setBounds(600, 400, 200, 30);
        tempid.setFont(new Font("SAN_SERIF", Font.BOLD, 18));
        tempid.setForeground(Color.RED);
        add(tempid);

        // Add and Back Buttons
        add = new JButton("ADD");
        add.setBounds(450, 500, 150, 40);
        add.setBackground(new Color(0, 204, 255));
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);

        back = new JButton("BACK");
        back.setBounds(250, 500, 150, 40);
        back.setBackground(new Color(128, 128, 128));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        // Frame settings
        setSize(900, 600);
        setLayout(null);
        setLocation(300, 50);
        setVisible(true);
        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        new AddEmployee();
    }
}