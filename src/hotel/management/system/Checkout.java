package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.Date;
import java.awt.event.*;

public class Checkout extends JFrame implements ActionListener{
    
    Choice ccustomer;
    JTextField tfroomnumber;
    JButton checkout,back;
    
    Checkout(){
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel text=new JLabel("Checkout");
        text.setBounds(100,30,350,50);
        text.setFont(new Font("Tahoma",Font.PLAIN,40));
        text.setForeground(Color.BLUE);
        add(text);
        
        JLabel lblid=new JLabel("Customer Id");
        lblid.setBounds(30,120,100,25);
        add(lblid);
        
        ccustomer=new Choice();
        ccustomer.setBounds(150,125,150,25);
        add(ccustomer);
        
        try {
            Conn c=new Conn();
            ResultSet rs=c.s.executeQuery("select * from customer");
            while(rs.next()) {
                ccustomer.add(rs.getString("number"));
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/tick.png"));
        Image i2=i1.getImage().getScaledInstance(20,20,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel tick=new JLabel(i3);
        tick.setBounds(310,125,20,20);
        add(tick);
        
        JLabel lblroom=new JLabel("Room Number");
        lblroom.setBounds(30,180,100,30);
        add(lblroom);
        
        tfroomnumber=new JTextField();
        tfroomnumber.setBounds(150,185,150,25);
        add(tfroomnumber);
        
        checkout=new JButton("Checkout");
        checkout.setBackground(Color.BLACK);
        checkout.setForeground(Color.WHITE);
        checkout.setBounds(30,250,120,30);
        checkout.addActionListener(this);
        add(checkout);
        
        back=new JButton("Back");
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.setBounds(170,250,120,30);
        back.addActionListener(this);
        add(back);
        
        ImageIcon i4=new ImageIcon(ClassLoader.getSystemResource("icons/sixth.jpg"));
        Image i5=i4.getImage().getScaledInstance(400,250,Image.SCALE_DEFAULT);
        ImageIcon i6=new ImageIcon(i5);
        JLabel image=new JLabel(i6);
        image.setBounds(350,50,400,250);
        add(image);
        
        setBounds(300,200,800,400);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource()==checkout) {
            String query1="delete from customer where number='"+ccustomer.getSelectedItem()+"' and room='"+tfroomnumber.getText()+"'";
            String query2="update room set availability ='Available' where roomnumber='"+tfroomnumber.getText()+"'";
            
            try {
                Conn c=new Conn();
                c.s.executeUpdate(query1);
                c.s.executeUpdate(query2);
                
                JOptionPane.showMessageDialog(null,"Checkout Done");
                
                setVisible(false);
                new Reception();
                
            } catch(Exception e) {
                e.printStackTrace();
            }
            
        } else {
            setVisible(false);
            new Reception();
        }
    }
    
    public static void main(String[] args) {
        new Checkout();
    }
}
