import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CarManagement extends JFrame implements ActionListener {

    JButton newCustomer,cars,back,employee,customerINFO,carSearch,updater,logout,ret_car;
    CarManagement()
    {
        setLayout(null);

        newCustomer= new JButton("New customer form");
        newCustomer.setBounds(40,40,200,25);
        newCustomer.setFont(new Font("Raleway",Font.BOLD,14));
        newCustomer.setBackground(Color.BLACK);
        newCustomer.setForeground(Color.WHITE);
        newCustomer.addActionListener(this);
        add(newCustomer);

        cars= new JButton("Cars");
        cars.setBounds(40,80,200,25);
        cars.setFont(new Font("Raleway",Font.BOLD,14));
        cars.setBackground(Color.BLACK);
        cars.setForeground(Color.WHITE);
        cars.addActionListener(this);
        add(cars);

        employee= new JButton("All employee");
        employee.setBounds(40,120,200,25);
        employee.setFont(new Font("Raleway",Font.BOLD,14));
        employee.setBackground(Color.BLACK);
        employee.setForeground(Color.WHITE);
        employee.addActionListener(this);
        add(employee);

        customerINFO= new JButton("Customer Info");
        customerINFO.setBounds(40,160,200,25);
        customerINFO.setFont(new Font("Raleway",Font.BOLD,14));
        customerINFO.setBackground(Color.BLACK);
        customerINFO.setForeground(Color.WHITE);
        customerINFO.addActionListener(this);
        add(customerINFO);

        updater= new JButton("Update Status");
        updater.setBounds(40,200,200,25);
        updater.setFont(new Font("Raleway",Font.BOLD,14));
        updater.setBackground(Color.BLACK);
        updater.setForeground(Color.WHITE);
        updater.addActionListener(this);
        add(updater);

        ret_car= new JButton("Return car");
        ret_car.setBounds(40,240,200,25);
        ret_car.setFont(new Font("Raleway",Font.BOLD,14));
        ret_car.setBackground(Color.BLACK);
        ret_car.setForeground(Color.WHITE);
        ret_car.addActionListener(this);
        add(ret_car);

        carSearch= new JButton("Search Car");
        carSearch.setBounds(40,280,200,25);
        carSearch.setFont(new Font("Raleway",Font.BOLD,14));
        carSearch.setBackground(Color.BLACK);
        carSearch.setForeground(Color.WHITE);
        carSearch.addActionListener(this);
        add(carSearch);

        logout= new JButton("Logout");
        logout.setBounds(40,320,200,25);
        logout.setFont(new Font("Raleway",Font.BOLD,14));
        logout.setBackground(Color.BLACK);
        logout.setForeground(Color.WHITE);
        logout.addActionListener(this);
        add(logout);

        back = new JButton("Back");
        back.setBounds(350,450,100,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icones/cartz.jpg"));
        Image i2=i1.getImage().getScaledInstance(450,350,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(300,40,450,350);
        add(image);

        setSize(800,600);
        setVisible(true);
        setLocation(340,50);
        getContentPane().setBackground(Color.WHITE);
    }

    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==newCustomer){
            setVisible(false);
            new AddNewCustomer();
        }
        else if(ae.getSource()==cars){
            setVisible(false);
            new Car();
        }else if(ae.getSource()==back){
            setVisible(false);
            new Dashboard();
        }else if(ae.getSource()==employee){
            setVisible(false);
            new DisCustomerInfo();
        }else if(ae.getSource()==customerINFO){
            setVisible(false);
            new DisCustomerInfo();
        }else if(ae.getSource()==carSearch){
            setVisible(false);
            new Search_car();
        }
        else if(ae.getSource()==updater){
            setVisible(false);
            new UpdateStatus();
        }else if(ae.getSource()==ret_car){
            setVisible(false);
            new ReturnCar();
        }else if(ae.getSource()==logout){
            setVisible(false);
            System.exit(0);
        }
    }
    public static void main(String[] args) {

        new CarManagement();
    }
}
