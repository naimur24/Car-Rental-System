import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class DisCustomerInfo extends JFrame implements ActionListener {

    JTable table;
    JButton back;
    DisCustomerInfo()
    {
        setLayout(null);

        JLabel tag= new JLabel("<---------All customer Info------->");
        tag.setBounds(285,25,400,50);
        tag.setFont(new Font("Raleway",Font.BOLD,20));
        add(tag);

        JLabel id= new JLabel("ID");
        id.setBounds(35,105,80,30);
        add(id);

        JLabel idNo= new JLabel("ID_number");
        idNo.setBounds(145,105,80,30);
        add(idNo);

        JLabel name= new JLabel("Name");
        name.setBounds(260,105,80,30);
        add(name);

        JLabel gender= new JLabel("Gender");
        gender.setBounds(360,105,80,30);
        add(gender);

        JLabel carNO= new JLabel("Car_NO");
        carNO.setBounds(450,105,80,30);
        add(carNO);

        JLabel time= new JLabel("Time");
        time.setBounds(580,105,80,30);
        add(time);

        JLabel deposit= new JLabel("Deposit_amount");
        deposit.setBounds(670,105,80,30);
        add(deposit);

        JLabel total= new JLabel("Total");
        total.setBounds(780,105,80,30);
        add(total);

        table=new JTable();
        table.setBounds(25,135,850,380);
        table.setFont(new Font("Raleway",Font.PLAIN,12));
        add(table);

        try{
            Conn conn=new Conn();
            String query="select * from new_customer_data";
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

        new DisCustomerInfo();
    }
}
