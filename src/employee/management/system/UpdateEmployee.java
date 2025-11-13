package employee.management.system;

import com.toedter.calendar.JDateChooser;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class UpdateEmployee extends JFrame implements ActionListener {
    JTextField  tfname, taddress, tphone, taadhar, temail, tsalary, tdesignation, tgender, tdepartment;
    JLabel tempid;
    JButton add,back;
    JDateChooser tdob; // Date picker
    JComboBox<String> genderComboBox, departmentComboBox; // Gender and Department ComboBoxes

    String number;
    UpdateEmployee(String number){

        setTitle("Employee Management System");
        
        this.number = number;
        getContentPane().setBackground(new Color(245, 245, 245));

        // Heading Label
        JLabel heading = new JLabel("Update Employee Details");
        heading.setBounds(320, 20, 500, 50);
        heading.setFont(new Font("serif", Font.BOLD, 28));
        heading.setForeground(new Color(54, 54, 54));
        add(heading);

        // Employee Name Label & Field
        JLabel name = new JLabel("Full Name:");
        name.setBounds(50, 100, 150, 30);
        name.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        add(name);

        JLabel tname = new JLabel();//JLabel so it cannot be changed
        tname.setBounds(200, 100, 200, 30);
        tname.setFont(new Font("Tahoma", Font.BOLD, 18));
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

        JLabel tdob = new JLabel();
        tdob.setBounds(200, 150, 200, 30);
        tdob.setFont(new Font("Tahoma", Font.BOLD, 16));
        add(tdob);

        // Gender
        JLabel gender = new JLabel("Gender:");
        gender.setBounds(450, 150, 150, 30);
        gender.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        add(gender);

        JLabel tgender = new JLabel();
        tgender.setBounds(600, 150, 200, 30);
        tdob.setFont(new Font("Tahoma", Font.BOLD, 20));
        add(tgender);

        
        // Department
        JLabel department = new JLabel("Department:");
        department.setBounds(50, 200, 150, 30);
        department.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        add(department);

        tdepartment = new JTextField();
        tdepartment.setBounds(200, 200, 200, 30);
        tdepartment.setBackground(Color.WHITE);
        add(tdepartment);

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

        JLabel taadhar = new JLabel();
        taadhar.setBounds(200, 400, 200, 30);
        taadhar.setBackground(Color.WHITE);
        add(taadhar);

        // Employee ID (Generated)
        JLabel empid = new JLabel("Employee ID:");
        empid.setBounds(450, 400, 150, 30);
        empid.setFont(new Font("SAN_SERIF", Font.PLAIN, 18));
        add(empid);

        tempid = new JLabel(); // 
        tempid.setBounds(600, 400, 200, 30);
        tempid.setFont(new Font("SAN_SERIF", Font.BOLD, 18));
        tempid.setForeground(Color.RED);
        add(tempid);

        
        try {
            conn c = new conn();
            String query = "select * from employee where empId = '"+number+"'";
            ResultSet resultSet = c.statement.executeQuery(query);
            while (resultSet.next()){
                tname.setText(resultSet.getString("name"));
                tfname.setText(resultSet.getString("fname"));
                tdob.setText(resultSet.getString("dob"));
                tgender.setText(resultSet.getString("gender"));
                tdepartment.setText(resultSet.getString("department"));
                tdesignation.setText(resultSet.getString("designation"));
                tsalary.setText(resultSet.getString("salary"));
                tphone.setText(resultSet.getString("phone"));
                temail.setText(resultSet.getString("email"));
                taddress.setText(resultSet.getString("address"));
                taadhar.setText(resultSet.getString("aadhar"));
                tempid.setText(resultSet.getString("empId"));
                
            }
        }catch (Exception e){
            e.printStackTrace();
        }


        add = new JButton("UPDATE");
        add.setBounds(450,550,150,40);
        add.setBackground(new Color(0, 204, 255));
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);

        back = new JButton("BACK");
        back.setBounds(250,550,150,40);
        back.setBackground(new Color(128, 128, 128));
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);


        setSize(900,700);
        setLayout(null);
        setLocation(300,50);
        setVisible(true);
        setLocationRelativeTo(null);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
      if (e.getSource() == add){
          String fname = tfname.getText();
          String department = tdepartment.getText();
          String designation = tdesignation.getText();
          String salary = tsalary.getText();
          String phone = tphone.getText();
          String email = temail.getText();
          String address = taddress.getText();

          try {
              conn c = new conn();
              String query = "update employee set fname = '"+fname+"',department = '"+department+"',designation = '"+designation+"', salary = '"+salary+"',  phone = '"+phone+"', email = '"+email+"',address = '"+address+"'  where empId = '"+number+"'";
              c.statement.executeUpdate(query);
              JOptionPane.showMessageDialog(null, "Details updated successfully");
              setVisible(false);
              new Main_class();
          }catch (Exception E){
              E.printStackTrace();
          }
      }else {
          setVisible(false);
          new View_Employee();
      }
    }

    public static void main(String[] args) {
        new UpdateEmployee("");
    }
}
