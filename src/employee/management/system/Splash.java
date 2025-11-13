package employee.management.system;

import javax.swing.*;
import java.awt.*;

public class Splash extends JFrame {

    Splash(){
        setTitle("Employee Management System");
        
        //add all visible content here which are to be displayed on the frame
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/front2.gif"));
        Image i2 = i1.getImage().getScaledInstance(1170,650, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);                       //JLabel for bringing the img on frame
        image.setBounds(0,0,1170,650);      //setBounds is used for position of img
        add(image);

        //setting how the frame is displayed
        setSize(1170,650);
        setLocation(200,50);
        setLayout(null);
        setVisible(true);
        setLocationRelativeTo(null);
        
        //for how long the frame will be visible 
        try{
            Thread.sleep(5000);        //close after 5sec
            setVisible(false);
            new Login();               //for opening login frame after 5sec
        }catch (Exception e){
            e.printStackTrace();
        }

    }

    public static void main(String[] args) {
        new Splash();
    }
}
