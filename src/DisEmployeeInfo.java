import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class DisEmployeeInfo extends JFrame implements ActionListener {

    JTable table;
    JButton back;
    DisEmployeeInfo()
    {
        setLayout(null);

        JLabel tag= new JLabel("<---------All Employee Info------->");
        tag.setBounds(285,25,400,50);
        tag.setFont(new Font("Raleway",Font.BOLD,20));
        add(tag);

        JLabel name= new JLabel("Name");
        name.setBounds(45,92,80,30);
        add(name);

        JLabel fname= new JLabel("Father Name");
        fname.setBounds(125,92,80,30);
        add(fname);

        JLabel phoneNO= new JLabel("Phone No");
        phoneNO.setBounds(225,92,80,30);
        add(phoneNO);

        JLabel gender= new JLabel("Gender");
        gender.setBounds(325,92,80,30);
        add(gender);

        JLabel email= new JLabel("Email");
        email.setBounds(425,92,80,30);
        add(email);

        JLabel marital= new JLabel("Marital status");
        marital.setBounds(500,92,80,30);
        add(marital);

        JLabel add= new JLabel("Address");
        add.setBounds(615,92,80,30);
        add(add);

        JLabel city= new JLabel("City");
        city.setBounds(710,92,80,30);
        add(city);

        JLabel salary= new JLabel("Salary");
        salary.setBounds(800,92,80,30);
        add(salary);

        table=new JTable();
        table.setBounds(25,120,850,400);
        table.setFont(new Font("Raleway",Font.PLAIN,12));
        add(table);

        try{
            Conn conn=new Conn();
            String query="select * from employee_details";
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

        new DisEmployeeInfo();
    }
}
