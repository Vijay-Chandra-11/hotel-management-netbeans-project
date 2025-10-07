package hotel.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Reception extends JFrame implements ActionListener {
    
    JButton newCustomer,rooms,department,allEmployee,customers,managerInfo,checkout,update,roomStatus,pickup,searchRoom,logout;
    
    Reception() {
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        newCustomer=new JButton("New Customer Form");
        newCustomer.setBackground(Color.BLACK);
        newCustomer.setForeground(Color.WHITE);
        newCustomer.setBounds(10,30,200,30);
        newCustomer.addActionListener(this);
        add(newCustomer);
        
        rooms=new JButton("Rooms");
        rooms.setBackground(Color.BLACK);
        rooms.setForeground(Color.WHITE);
        rooms.setBounds(10,70,200,30);
        rooms.addActionListener(this);
        add(rooms);
        
        department=new JButton("Department");
        department.setBackground(Color.BLACK);
        department.setForeground(Color.WHITE);
        department.setBounds(10,110,200,30);
        department.addActionListener(this);
        add(department);
        
        allEmployee=new JButton("All Employees");
        allEmployee.setBackground(Color.BLACK);
        allEmployee.setForeground(Color.WHITE);
        allEmployee.setBounds(10,150,200,30);
        allEmployee.addActionListener(this);
        add(allEmployee);
        
        customers=new JButton("Customer Info");
        customers.setBackground(Color.BLACK);
        customers.setForeground(Color.WHITE);
        customers.setBounds(10,190,200,30);
        customers.addActionListener(this);
        add(customers);
        
        managerInfo=new JButton("Manager Info");
        managerInfo.setBackground(Color.BLACK);
        managerInfo.setForeground(Color.WHITE);
        managerInfo.setBounds(10,230,200,30);
        managerInfo.addActionListener(this);
        add(managerInfo);
        
        checkout=new JButton("Checkout");
        checkout.setBackground(Color.BLACK);
        checkout.setForeground(Color.WHITE);
        checkout.setBounds(10,270,200,30);
        checkout.addActionListener(this);
        add(checkout);
        
        update=new JButton("Update Status");
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        update.setBounds(10,310,200,30);
        update.addActionListener(this);
        add(update);
        
        roomStatus=new JButton("Update Room Status");
        roomStatus.setBackground(Color.BLACK);
        roomStatus.setForeground(Color.WHITE);
        roomStatus.setBounds(10,350,200,30);
        roomStatus.addActionListener(this);
        add(roomStatus);
        
        pickup=new JButton("Pickup Service");
        pickup.setBackground(Color.BLACK);
        pickup.setForeground(Color.WHITE);
        pickup.setBounds(10,390,200,30);
        pickup.addActionListener(this);
        add(pickup);
        
        searchRoom=new JButton("Search Room");
        searchRoom.setBackground(Color.BLACK);
        searchRoom.setForeground(Color.WHITE);
        searchRoom.setBounds(10,430,200,30);
        searchRoom.addActionListener(this);
        add(searchRoom);
        
        logout=new JButton("Logout");
        logout.setBackground(Color.BLACK);
        logout.setForeground(Color.WHITE);
        logout.setBounds(10,470,200,30);
        logout.addActionListener(this);
        add(logout);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/fourth.jpg"));
        JLabel image=new JLabel(i1);
        image.setBounds(250,30,500,470);
        add(image);
        
        setBounds(350,200,800,570);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource()==newCustomer) {
            setVisible(false);
            new AddCustomer();
        } else if(ae.getSource()==rooms) {
            setVisible(false);
            new Room();
        } else if(ae.getSource()==department) {
            setVisible(false);
            new Department();
        } else if(ae.getSource()==allEmployee) {
            setVisible(false);
            new EmployeeInfo();
        } else if(ae.getSource()==customers) {
            setVisible(false);
            new CustomerInfo();
        } else if(ae.getSource()==managerInfo) {
            setVisible(false);
            new ManagerInfo();
        } else if(ae.getSource()==checkout) {
            setVisible(false);
            new Checkout();
        } else if(ae.getSource()==update) {
            setVisible(false);
            new UpdateCheck();
        } else if(ae.getSource()==roomStatus) {
            setVisible(false);
            new UpdateRoom();
        } else if(ae.getSource()==pickup) {
            setVisible(false);
            new Pickup();
        } else if(ae.getSource()==searchRoom) {
            setVisible(false);
            new SearchRoom();
        } else if(ae.getSource()==logout) {
            setVisible(false);
            System.exit(0);
        }
    }
    
    public static void main(String[] args) {
        new Reception();
    }
}
