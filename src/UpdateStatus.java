import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;

public class UpdateStatus extends JFrame implements ActionListener {

    Choice cID;;
    JTextField handInTime,carTextF,nameTextF,depositTextField,pendingTextField;
    JButton update,check,back;
    UpdateStatus()
    {
        setLayout(null);

        JLabel tag=new JLabel("Update Status");
        tag.setBounds(120,50,500,30);
        tag.setFont(new Font("Raleway",Font.BOLD,26));
        add(tag);

        JLabel id_Number=new JLabel("Customer ID_Number :");
        id_Number.setBounds(40,120,200,30);
        id_Number.setFont(new Font("Raleway",Font.BOLD,16));
        add(id_Number);

        cID=new Choice();
        cID.setBounds(250,125,130,30);
        add(cID);
        try
        {
            Conn conn=new Conn();
            String query="select * from new_customer_data";
            ResultSet rs=conn.s.executeQuery(query);
            while(rs.next()){
                cID.add(rs.getString("ID_number"));
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        JLabel carNO=new JLabel("Car no :");
        carNO.setBounds(40,165,100,30);
        carNO.setFont(new Font("Raleway",Font.BOLD,17));
        add(carNO);

        carTextF=new JTextField();
        carTextF.setBounds(250,165,130,25);
        carTextF.setBackground(Color.WHITE);
        add(carTextF);

        JLabel name=new JLabel("Name :");
        name.setBounds(40,210,100,30);
        name.setFont(new Font("Raleway",Font.BOLD,17));
        add(name);

        nameTextF=new JTextField();
        nameTextF.setBounds(250,210,130,25);
        nameTextF.setBackground(Color.WHITE);
        add(nameTextF);

        JLabel handIn=new JLabel("Purchase Time:");
        handIn.setBounds(40,250,200,30);
        handIn.setFont(new Font("Raleway",Font.BOLD,17));
        add(handIn);

        handInTime=new JTextField();
        handInTime.setBounds(250,250,130,25);
        handInTime.setBackground(Color.WHITE);
        add(handInTime);

        JLabel deposit=new JLabel("Amount paid :");
        deposit.setBounds(40,295,250,30);
        deposit.setFont(new Font("Raleway",Font.BOLD,17));
        add(deposit);

        depositTextField=new JTextField();
        depositTextField.setBounds(250,295,130,25);
        depositTextField.setBackground(Color.WHITE);
        add(depositTextField);

        JLabel pending=new JLabel("Pending amount :");
        pending.setBounds(40,340,250,30);
        pending.setFont(new Font("Raleway",Font.BOLD,17));
        add(pending);

        pendingTextField=new JTextField();
        pendingTextField.setBounds(250,340,130,25);
        pendingTextField.setBackground(Color.WHITE);
        pendingTextField.addActionListener(this);
        add(pendingTextField);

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
            String id=cID.getSelectedItem();
            String query="select * from new_customer_data where ID_number='"+id+"'";
            try{
                Conn conn=new Conn();
                ResultSet rs=conn.s.executeQuery(query);
                while(rs.next()){
                    carTextF.setText(rs.getString("Car_no"));
                    nameTextF.setText(rs.getString("Name"));
                    handInTime.setText(rs.getString("Time"));
                    depositTextField.setText(rs.getString("Deposit_amount"));

                    String Price=rs.getString("Total");
                    int amountPaid=Integer.parseInt(Price)-Integer.parseInt(depositTextField.getText());
                    pendingTextField.setText(""+amountPaid);
                }
            }catch(Exception e){
                e.printStackTrace();
            }
        }else if(ae.getSource()==update){

                    String ID_number= cID.getSelectedItem();
                    String Car_no=carTextF.getText();
                    String Name=nameTextF.getText();
                    String Time=handInTime.getText();
                    String Deposit_amount=depositTextField.getText();

                    try{
                        Conn conn=new Conn();
                        conn.s.executeUpdate("update new_customer_data set ID_number='"+ID_number+"',Car_no='"+Car_no+"',Name='"+Name+"',Time='"+Time+"',Deposit_amount='"+Deposit_amount+"'where ID_number='"+ID_number+"'");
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
        new UpdateStatus();
    }
}
