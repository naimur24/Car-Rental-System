import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class ReturnCar extends JFrame implements ActionListener {

    Choice c;;
    JTextField ave,carNameTextF,carRegTextF;
    JButton update,check,back;
    ReturnCar()
    {
        setLayout(null);

        JLabel tag=new JLabel(" Return car");
        tag.setBounds(120,50,500,30);
        tag.setFont(new Font("Raleway",Font.BOLD,26));
        add(tag);

        JLabel carNum=new JLabel(" Car Number :");
        carNum.setBounds(40,120,200,30);
        carNum.setFont(new Font("Raleway",Font.BOLD,16));
        add(carNum);

        c=new Choice();
        c.setBounds(250,125,130,30);
        add(c);
        try
        {
            Conn conn=new Conn();
            String query="select * from Add_cars";
            ResultSet rs=conn.s.executeQuery(query);
            while(rs.next()){
                c.add(rs.getString("car_no"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel carNO=new JLabel("Car Name :");
        carNO.setBounds(40,165,100,30);
        carNO.setFont(new Font("Raleway",Font.BOLD,17));
        add(carNO);

        carNameTextF=new JTextField();
        carNameTextF.setBounds(250,165,130,25);
        carNameTextF.setBackground(Color.WHITE);
        add(carNameTextF);

        JLabel name=new JLabel("Reg_No :");
        name.setBounds(40,210,100,30);
        name.setFont(new Font("Raleway",Font.BOLD,17));
        add(name);

        carRegTextF=new JTextField();
        carRegTextF.setBounds(250,210,130,25);
        carRegTextF.setBackground(Color.WHITE);
        add(carRegTextF);

        JLabel handIn=new JLabel(" Available:");
        handIn.setBounds(40,250,200,30);
        handIn.setFont(new Font("Raleway",Font.BOLD,17));
        add(handIn);

        ave=new JTextField();
        ave.setBounds(250,250,130,25);
        ave.setBackground(Color.WHITE);
        add(ave);


        check = new JButton("Check");
        check.setBounds(60,420,100,30);
        check.setBackground(Color.BLACK);
        check.setForeground(Color.WHITE);
        check.addActionListener(this);
        add(check);

        update = new JButton("Update");
        update.setBounds(220,420,100,30);
        update.setBackground(Color.BLACK);
        update.setForeground(Color.WHITE);
        update.addActionListener(this);
        add(update);

        back = new JButton("Back");
        back.setBounds(120,480,150,22);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        setSize(800,700);
        setVisible(true);
        setLocation(350,10);
        getContentPane().setBackground(Color.WHITE);
    }

    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==check){
            String id=c.getSelectedItem();
            String query="select * from Add_cars where car_no='"+id+"'";
            try{
                Conn conn=new Conn();
                ResultSet rs=conn.s.executeQuery(query);
                while(rs.next()){
                    carNameTextF.setText(rs.getString("car_name"));
                    carRegTextF.setText(rs.getString("car_reg_No"));
                    ave.setText(rs.getString("Available"));
                }
            }catch(Exception e){
                e.printStackTrace();
            }
        }else if(ae.getSource()==update){

            String car_no= c.getSelectedItem();
            String car_name=carNameTextF.getText();
            String car_reg_No=carRegTextF.getText();
            String Available=ave.getText();

            try{
                Conn conn=new Conn();
                conn.s.executeUpdate("update Add_cars set car_no='"+car_no+"',car_name='"+car_name+"',car_reg_No='"+car_reg_No+"',Available='"+Available+"'where car_no='"+car_no+"'  ");
                JOptionPane.showMessageDialog(null,"Data update successfully");
                setVisible(false);
                new CarManagement();

            }catch(Exception e){
                e.printStackTrace();
            }
        }else if(ae.getSource()==back){
            setVisible(false);
            new CarManagement();
        }
    }
    public static void main(String[] args) {
        new ReturnCar();
    }
}

