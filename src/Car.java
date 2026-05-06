import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;


public class Car extends JFrame implements ActionListener {

    JTable table;
    JButton back;
    Car()
    {
        setLayout(null);

        JLabel tag= new JLabel("<---------All car list------->");
        tag.setBounds(270,40,400,50);
        tag.setFont(new Font("Raleway",Font.BOLD,30));
        add(tag);

        JLabel reg= new JLabel("car_reg_No");
        reg.setBounds(20,125,80,30);
        add(reg);

        JLabel carName= new JLabel("car_name");
        carName.setBounds(110,125,80,30);
        add(carName);

        JLabel carModel= new JLabel("car_model");
        carModel.setBounds(198,125,80,30);
        add(carModel);

        JLabel price= new JLabel("Price_per");
        price.setBounds(278,125,80,30);
        add(price);

        JLabel available= new JLabel("Available");
        available.setBounds(363,125,80,30);
        add(available);

        JLabel carNo= new JLabel("car_no");
        carNo.setBounds(460,125,80,30);
        add(carNo);

        table =new JTable();
        table.setBounds(10,155,530,350);
        table.setFont(new Font("Raleway",Font.PLAIN,14));
        add(table);
        try{
            Conn conn=new Conn();
            String query="select * from Add_cars";
            ResultSet rs=conn.s.executeQuery(query);
            table.setModel(DbUtils.resultSetToTableModel(rs));

        }catch(Exception e){
            e.printStackTrace();
        }

        back = new JButton("Back");
        back.setBounds(400,520,100,30);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icones/cartz.jpg"));
        Image i2=i1.getImage().getScaledInstance(330,250,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(550,130,330,250);
        add(image);

        setSize(900,700);
        setVisible(true);
        setLocation(350,10);
        getContentPane().setBackground(Color.WHITE);

    }

    public void actionPerformed(ActionEvent ae)
    {
        setVisible(false);
        new CarManagement();
    }

    public static void main(String[] args) {

        new Car();
    }
}
