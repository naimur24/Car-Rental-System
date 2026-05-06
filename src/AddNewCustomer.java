import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.ResultSet;
import java.util.Date;

public class AddNewCustomer extends JFrame implements ActionListener {

    JComboBox idcombo;
    JTextField idTextField,nameTextField,depositTextField,totalTextField;
    JRadioButton maleButton,femaleButton;
    Choice carno;
    JLabel handInTime;
    JButton add,back;
    AddNewCustomer()
    {
        setLayout(null);

        JLabel PersonalDetail=new JLabel(" New customer details");
        PersonalDetail.setBounds(150,50,500,30);
        PersonalDetail.setFont(new Font("Raleway",Font.BOLD,26));
        add(PersonalDetail);

        JLabel id=new JLabel("ID :");
        id.setBounds(40,120,250,30);
        id.setFont(new Font("Raleway",Font.BOLD,20));
        add(id);

        String availableoptions[]={"NID NO.","Passport No.","Licence No."};
        idcombo=new JComboBox(availableoptions);
        idcombo.setBounds(180,120,200,30);
        idcombo.setFont(new Font("Raleway",Font.PLAIN,16));
        idcombo.setBackground(Color.WHITE);
        add(idcombo);

        JLabel id_Number=new JLabel("ID_Number :");
        id_Number.setBounds(40,170,250,30);
        id_Number.setFont(new Font("Raleway",Font.BOLD,20));
        add(id_Number);

        idTextField=new JTextField();
        idTextField.setBounds(180,170,200,30);
        idTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(idTextField);

        JLabel name=new JLabel("Name :");
        name.setBounds(40,220,250,30);
        name.setFont(new Font("Raleway",Font.BOLD,20));
        add(name);

        nameTextField=new JTextField();
        nameTextField.setBounds(180,220,200,30);
        nameTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(nameTextField);

        JLabel gender=new JLabel("Gender :");
        gender.setBounds(40,270,200,30);
        gender.setFont(new Font("Raleway",Font.BOLD,20));
        add(gender);

        maleButton=new JRadioButton("Male");
        maleButton.setBounds(180,270,70,30);
        maleButton.setFont(new Font("raleway",Font.PLAIN,16));
        maleButton.setForeground(Color.BLACK);
        add(maleButton);

        femaleButton=new JRadioButton("Female");
        femaleButton.setBounds(300,270,80,30);
        femaleButton.setFont(new Font("raleway",Font.PLAIN,16));
        femaleButton.setForeground(Color.BLACK);
        add(femaleButton);

        ButtonGroup bg=new ButtonGroup();
        bg.add(maleButton);
        bg.add(femaleButton);

        JLabel country=new JLabel("Country :");
        country.setBounds(40,320,250,30);
        country.setFont(new Font("Raleway",Font.BOLD,20));
        add(country);

        JTextField countryTextField=new JTextField();
        countryTextField.setBounds(180,320,200,30);
        countryTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(countryTextField);

        JLabel carNO=new JLabel("Car no :");
        carNO.setBounds(40,370,100,30);
        carNO.setFont(new Font("Raleway",Font.BOLD,20));
        add(carNO);

        carno=new Choice();
        try{
            Conn conn=new Conn();
            String query="select * from Add_cars where Available='YES'";
            ResultSet rs=conn.s.executeQuery(query);
            while(rs.next()){
                carno.add(rs.getString("car_no"));
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        carno.setBounds(180,370,200,30);
        carno.setFont(new Font("Raleway",Font.PLAIN,16));
        add(carno);

        JLabel handIn=new JLabel("Purchase Time:");
        handIn.setBounds(40,420,200,30);
        handIn.setFont(new Font("Raleway",Font.BOLD,20));
        add(handIn);

        Date date=new Date();

        handInTime=new JLabel(""+date);
        handInTime.setBounds(188,420,220,30);
        handInTime.setFont(new Font("Raleway",Font.PLAIN,16));
        add(handInTime);

        JLabel deposit=new JLabel("Deposit :");
        deposit.setBounds(40,470,250,30);
        deposit.setFont(new Font("Raleway",Font.BOLD,20));
        add(deposit);

        depositTextField=new JTextField();
        depositTextField.setBounds(180,470,200,30);
        depositTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(depositTextField);

        JLabel Total=new JLabel("Total amount :");
        Total.setBounds(40,520,250,30);
        Total.setFont(new Font("Raleway",Font.BOLD,20));
        add(Total);

        totalTextField=new JTextField();
        totalTextField.setBounds(180,520,200,30);
        totalTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(totalTextField);

        add=new JButton("Add");
        add.setBounds(80,600,100,25);
        add.setBackground(Color.RED);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);

        back=new JButton("Back");
        back.setBounds(250,600,100,25);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        back.addActionListener(this);
        add(back);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icones/happy.jpg"));
        Image i2=i1.getImage().getScaledInstance(350,250,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(430,150,350,250);
        add(image);

        setSize(800,700);
        setVisible(true);
        setLocation(350,10);
        getContentPane().setBackground(Color.WHITE);
    }

    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==add){
            String ID=(String)idcombo.getSelectedItem();
            String ID_number=idTextField.getText();
            String Name=nameTextField.getText();
            String Gender=null;
            if(maleButton.isSelected()){
                Gender="Male";
            }else if(femaleButton.isSelected()){
                Gender="Female";
            }
            String Car_no=carno.getSelectedItem();
            String Time=handInTime.getText();
            String Deposit_amount=depositTextField.getText();
            String Total=totalTextField.getText();

            try{
                Conn conn=new Conn();
                String query="insert into new_customer_data values('"+ID+"','"+ID_number+"','"+Name+"','"+Gender+"','"+Car_no+"','"+Time+"','"+Deposit_amount+"','"+Total+"')";
                String query2="update Add_cars set Available='NO' where car_no = '"+Car_no+"'";

                conn.s.executeUpdate(query);
                conn.s.executeUpdate(query2);

                JOptionPane.showMessageDialog(null,"New customer adder successfully.");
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

        new AddNewCustomer();
    }
}
