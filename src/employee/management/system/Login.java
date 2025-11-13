package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    JTextField tusername; // for text box 
    JPasswordField tpassword; // for password box
    JButton login, back; // for 2 buttons - login & back

    Login() { 
        setTitle("Employee Management System");
        
        int verticalCenter = 150; // Adjusted value to place components in the vertical center of the frame
        
        // Username label and text field
        JLabel username = new JLabel("Username");
        username.setBounds(100, verticalCenter, 100, 30); // Adjusted y-coordinate
        add(username);

        tusername = new JTextField();
        tusername.setBounds(220, verticalCenter, 150, 30); // Adjusted y-coordinate
        add(tusername);

        // Password label and password field
        JLabel password = new JLabel("Password");
        password.setBounds(100, verticalCenter + 50, 100, 30); // Adjusted y-coordinate
        add(password);

        tpassword = new JPasswordField();
        tpassword.setBounds(220, verticalCenter + 50, 150, 30); // Adjusted y-coordinate
        add(tpassword);

        // Login button
        login = new JButton("LOGIN");
        login.setBounds(220, verticalCenter + 110, 100, 30); // Adjusted y-coordinate
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);

        // Back button
        back = new JButton("BACK");
        back.setBounds(330, verticalCenter + 110, 100, 30); // Adjusted y-coordinate
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        // Decorative Image
        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icons/second.jpg"));
        Image i22 = i11.getImage().getScaledInstance(600, 400, Image.SCALE_DEFAULT);
        ImageIcon i33 = new ImageIcon(i22);
        JLabel imgg = new JLabel(i33);
        imgg.setBounds(350, 10, 800, 500);
        add(imgg);

        // Background Image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/LoginB.jpg"));
        Image i2 = i1.getImage().getScaledInstance(800, 500, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel img = new JLabel(i3);
        img.setBounds(0, 0, 800, 500);
        add(img);

        setSize(800, 500);
        setLocation(450, 200);
        setLayout(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == login) {
            String username = tusername.getText();
            String password = new String(tpassword.getPassword());

            try {
                conn connection = new conn();
                String query = "SELECT * FROM login WHERE username = '" + username + "' AND password = '" + password + "'";
                ResultSet resultSet = connection.statement.executeQuery(query);

                if (resultSet.next()) {
                    JOptionPane.showMessageDialog(null, "Login Successful");
                    setVisible(false);
                    new Main_class(); // Navigates to the main application
                } else {
                    JOptionPane.showMessageDialog(null, "Invalid username or password");
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "An error occurred while trying to login.");
            }
        } else if (e.getSource() == back) {
            System.exit(0); // Exits the application
        }
    }

    public static void main(String[] args) {
        new Login();
    }
}

