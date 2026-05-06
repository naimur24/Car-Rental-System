import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddDriver extends JFrame implements ActionListener {

    JTextField car_regTextField,nameTextField,ageTextField,licenceTextField,nidTextField;
    JComboBox genderCombo,availableCombo;
    JButton add,cancel;
    AddDriver()
    {
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icones/usher.jpg"));
        Image i2=i1.getImage().getScaledInstance(280,220,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(475, 150, 280, 220);
        add(image);

        JLabel PersonalDetail=new JLabel(" Add Driver details");
        PersonalDetail.setBounds(100,50,500,30);
        PersonalDetail.setFont(new Font("Raleway",Font.BOLD,26));
        add(PersonalDetail);


        JLabel car_reg=new JLabel("Car_reg. no :");
        car_reg.setBounds(100,110,200,30);
        car_reg.setFont(new Font("Raleway",Font.BOLD,20));
        add(car_reg);

        car_regTextField=new JTextField();
        car_regTextField.setBounds(250,110,200,30);
        car_regTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(car_regTextField);

        JLabel name=new JLabel("Name :");
        name.setBounds(100,155,200,30);
        name.setFont(new Font("Raleway",Font.BOLD,20));
        add(name);

        nameTextField=new JTextField();
        nameTextField.setBounds(250,160,200,30);
        nameTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(nameTextField);

        JLabel age=new JLabel("Age :");
        age.setBounds(100,200,200,30);
        age.setFont(new Font("Raleway",Font.BOLD,20));
        add(age);

        ageTextField=new JTextField();
        ageTextField.setBounds(250,200,200,30);
        ageTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(ageTextField);

        JLabel licence_no=new JLabel("Licence no :");
        licence_no.setBounds(100,250,200,30);
        licence_no.setFont(new Font("Raleway",Font.BOLD,20));
        add(licence_no);

        licenceTextField=new JTextField();
        licenceTextField.setBounds(250,250,200,30);
        licenceTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(licenceTextField);

        JLabel nid_no=new JLabel("NID no :");
        nid_no.setBounds(100,300,200,30);
        nid_no.setFont(new Font("Raleway",Font.BOLD,20));
        add(nid_no);

        nidTextField=new JTextField();
        nidTextField.setBounds(250,300,200,30);
        nidTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(nidTextField);

        JLabel gender=new JLabel("Gender :");
        gender.setBounds(100,350,200,30);
        gender.setFont(new Font("Raleway",Font.BOLD,20));
        add(gender);

        String genderOptions[] = {"Male","Female"};
        genderCombo=new JComboBox(genderOptions);
        genderCombo.setBounds(250,350,200,30);
        genderCombo.setFont(new Font("Raleway",Font.PLAIN,16));
        genderCombo.setBackground(Color.WHITE);
        add(genderCombo);

        JLabel available=new JLabel("Available :");
        available.setBounds(100,400,200,30);
        available.setFont(new Font("Raleway",Font.BOLD,20));
        add(available);

        String availableOptions[] = {"YES","NO"};
        availableCombo=new JComboBox(availableOptions);
        availableCombo.setBounds(250,400,200,30);
        availableCombo.setFont(new Font("Raleway",Font.PLAIN,16));
        availableCombo.setBackground(Color.WHITE);
        add(availableCombo);

        add=new JButton("Add Driver");
        add.setBounds(100,480,100,25);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);

        cancel=new JButton("Cancel");
        cancel.setBounds(300,480,100,25);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        add(cancel);

        setSize(800,700);
        setVisible(true);
        setLocation(350,10);
    }

    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==add){

            String car_reg_No=car_regTextField.getText();
            String Name=nameTextField.getText();
            String Age=ageTextField.getText();
            String Licence_no=licenceTextField.getText();
            String NID_no=nidTextField.getText();
            String Gender=(String)genderCombo.getSelectedItem();
            String Available=(String)availableCombo.getSelectedItem();

            if(car_reg_No.equals("")){
                JOptionPane.showMessageDialog(null,"Registration no. should not be empty");
                return;
            }
            if(Name.equals("")){
                JOptionPane.showMessageDialog(null,"Name should not be empty");
                return;
            }
            if(Age.equals("")){
                JOptionPane.showMessageDialog(null,"Age should not be empty");
                return;
            }
            if(Licence_no.equals("")){
                JOptionPane.showMessageDialog(null,"Licence no. should not be empty");
                return;
            }
            if(NID_no.equals("")){
                JOptionPane.showMessageDialog(null,"NID no. should not be empty");
                return;
            }
            if(Gender.equals("")){
                JOptionPane.showMessageDialog(null,"One must be selected");
                return;
            }
            if(Available.equals("")){
                JOptionPane.showMessageDialog(null," One must be selected");
                return;
            }


            try{
                Conn conn = new Conn();
                String query="insert into Driver_details values('"+car_reg_No+"','"+Name+"','"+Age+"','"+Licence_no+"','"+NID_no+"','"+Gender+"','"+Available+"')";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Driver added successfully.");
                setVisible(false);

            }catch(Exception e){
                e.printStackTrace();
            }
        }else if(ae.getSource()==cancel){
            setVisible(false);
        }
    }
    public static void main(String[] args) {
        new AddDriver();
    }
}
