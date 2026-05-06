import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import net.proteanit.sql.*;

public class Search_car extends JFrame implements ActionListener {

    JTable table;
    JCheckBox Available;
    JComboBox carOption;
    JButton submit,back;
    Search_car()
    {
        setLayout(null);

        JLabel carname=new JLabel("Car Name : ");
        carname.setBounds(40,120,150,20);
        carname.setFont(new Font("Raleway",Font.BOLD,16));
        carname.setBackground(Color.WHITE);
        add(carname);

        String availableOptions[]={"Toyota","Honda","Suzuki"};
        carOption= new JComboBox(availableOptions);
        carOption.setBounds(150,122,120,20);
        carOption.setFont(new Font("Raleway",Font.PLAIN,14));
        carOption.setBackground(Color.WHITE);
        add(carOption);

        Available=new JCheckBox("Only show available");
        Available.setBounds(550,120,180,20);
        Available.setFont(new Font("Raleway",Font.BOLD,14));
        Available.setBackground(Color.WHITE);
        add(Available);


        JLabel tag= new JLabel("Search for car");
        tag.setBounds(350,40,400,50);
        tag.setFont(new Font("Raleway",Font.BOLD,25));
        add(tag);

        JLabel reg= new JLabel("car_reg_No");
        reg.setBounds(40,170,80,30);
        add(reg);

        JLabel carName= new JLabel("car_name");
        carName.setBounds(180,170,80,30);
        add(carName);

        JLabel carModel= new JLabel("car_model");
        carModel.setBounds(330,170,80,30);
        add(carModel);

        JLabel price= new JLabel("Price_per_Day");
        price.setBounds(460,170,110,30);
        add(price);

        JLabel available= new JLabel("Available");
        available.setBounds(610,170,80,30);
        add(available);

        JLabel carNo= new JLabel("car_no");
        carNo.setBounds(780,170,80,30);
        add(carNo);

        table =new JTable();
        table.setBounds(20,200,850,320);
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

        submit = new JButton("Submit");
        submit.setBounds(260,550,100,30);
        submit.setBackground(Color.BLACK);
        submit.setForeground(Color.WHITE);
        submit.addActionListener(this);
        add(submit);

        back = new JButton("Back");
        back.setBounds(480,550,100,30);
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
        if(ae.getSource()==submit){
            try{
               String query1="select * from Add_cars where car_name='"+carOption.getSelectedItem()+"'";
               String query2="select * from Add_cars where Available='YES' and car_name= '"+carOption.getSelectedItem()+"'";

               Conn conn=new Conn();
               ResultSet rs;
               if(Available.isSelected()){
                   rs=conn.s.executeQuery(query2);
               }else{
                   rs=conn.s.executeQuery(query1);
               }
               table.setModel(DbUtils.resultSetToTableModel(rs));


            }catch(Exception e){
                e.printStackTrace();
            }

        } else if (ae.getSource()==back) {
            setVisible(false);
            new CarManagement();

        }
    }

    public static void main(String[] args) {

        new Search_car();
    }
}
