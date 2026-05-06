import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddEmployee extends JFrame implements ActionListener {

    JLabel Name,Father_Name,Phone_No,gender,Marital_status,Email,Address,City,Salary;
    JTextField nameTextField,fnameTextField,phoneTextField,emailTextField,addressTextField,cityTextField,salaryTextField;
    JRadioButton marriedButton,unmarriedButton,maleButton,femaleButton;
    JButton add,cancel;
    AddEmployee()
    {
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel PersonalDetail=new JLabel("Employee Details");
        PersonalDetail.setBounds(240,50,600,30);
        PersonalDetail.setFont(new Font("Raleway",Font.BOLD,26));
        add(PersonalDetail);

        Name=new JLabel("Name :");
        Name.setBounds(100,110,200,30);
        Name.setFont(new Font("Raleway",Font.BOLD,20));
        add(Name);

        nameTextField=new JTextField();
        nameTextField.setBounds(250,110,400,30);
        nameTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(nameTextField);

        Father_Name=new JLabel("Father's Name :");
        Father_Name.setBounds(100,155,200,30);
        Father_Name.setFont(new Font("Raleway",Font.BOLD,20));
        add(Father_Name);

        fnameTextField=new JTextField();
        fnameTextField.setBounds(250,155,400,30);
        fnameTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(fnameTextField);

        Phone_No=new JLabel("Phone No :");
        Phone_No.setBounds(100,200,200,30);
        Phone_No.setFont(new Font("Raleway",Font.BOLD,20));
        add(Phone_No);

        phoneTextField=new JTextField();
        phoneTextField.setBounds(250,200,400,30);
        phoneTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(phoneTextField);

        gender=new JLabel("Gender :");
        gender.setBounds(100,245,200,30);
        gender.setFont(new Font("Raleway",Font.BOLD,20));
        add(gender);

        maleButton=new JRadioButton("Male");
        maleButton.setBounds(250,245,70,30);
        maleButton.setFont(new Font("raleway",Font.PLAIN,16));
        maleButton.setForeground(Color.BLACK);
        add(maleButton);

        femaleButton=new JRadioButton("Female");
        femaleButton.setBounds(400,245,80,30);
        femaleButton.setFont(new Font("raleway",Font.PLAIN,16));
        femaleButton.setForeground(Color.BLACK);
        add(femaleButton);

        ButtonGroup bg=new ButtonGroup();
        bg.add(maleButton);
        bg.add(femaleButton);

        Email=new JLabel("E-mail :");
        Email.setBounds(100,290,200,30);
        Email.setFont(new Font("Raleway",Font.BOLD,20));
        add(Email);

        emailTextField=new JTextField();
        emailTextField.setBounds(250,295,400,30);
        emailTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(emailTextField);

        Marital_status=new JLabel("Marital status :");
        Marital_status.setBounds(100,335,200,30);
        Marital_status.setFont(new Font("Raleway",Font.BOLD,20));
        add(Marital_status);

        marriedButton=new JRadioButton("Married");
        marriedButton.setBounds(250,335,100,30);
        marriedButton.setFont(new Font("Osward",Font.PLAIN,16));
        add(marriedButton);

        unmarriedButton=new JRadioButton("Unmarried");
        unmarriedButton.setBounds(450,335,100,30);
        unmarriedButton.setFont(new Font("Osward",Font.PLAIN,16));
        add(unmarriedButton);

        ButtonGroup ms=new ButtonGroup();
        ms.add(marriedButton);
        ms.add(unmarriedButton);

        Address=new JLabel("Address :");
        Address.setBounds(100,380,200,30);
        Address.setFont(new Font("Raleway",Font.BOLD,20));
        add(Address);

        addressTextField=new JTextField();
        addressTextField.setBounds(250,385,400,30);
        addressTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(addressTextField);

        City=new JLabel("City :");
        City.setBounds(100,425,200,30);
        City.setFont(new Font("Raleway",Font.BOLD,20));
        add(City);

        cityTextField=new JTextField();
        cityTextField.setBounds(250,425,400,30);
        cityTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(cityTextField);

        Salary=new JLabel("Salary :");
        Salary.setBounds(100,465,200,30);
        Salary.setFont(new Font("Raleway",Font.BOLD,20));
        add(Salary);

        salaryTextField=new JTextField();
        salaryTextField.setBounds(250,465,400,30);
        salaryTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(salaryTextField);

        add=new JButton("Add Employee");
        add.setBounds(180,570,150,25);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);

        cancel=new JButton("Cancel");
        cancel.setBounds(450,570,100,25);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        add(cancel);

        setSize(800,750);
        setVisible(true);
        setLocation(350,10);
    }

    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==add) {

            String Name = nameTextField.getText();
            String Father_Name = fnameTextField.getText();
            String Phone_No = phoneTextField.getText();
            String Gender = null;
            if (maleButton.isSelected()) {
                Gender = "Male";
            } else if (femaleButton.isSelected()) {
                Gender = "Female";
            }

            String Email = emailTextField.getText();
            String marital = null;
            if (marriedButton.isSelected()) {
                marital = "Married";
            } else if (unmarriedButton.isSelected()) {
                marital = "Unmarried";
            }

            String Address = addressTextField.getText();
            String City = cityTextField.getText();
            String Salary = salaryTextField.getText();

            if (Name.equals("")) {
                JOptionPane.showMessageDialog(null, "Name should not be empty");
                return;
            } else if (Father_Name.equals("")) {
                JOptionPane.showMessageDialog(null, "Father name should not be empty");
                return;
            } else if (Phone_No.equals("")) {
                JOptionPane.showMessageDialog(null, "Phone number should not be empty");
                return;
            } else if (Gender.equals("")) {
                JOptionPane.showMessageDialog(null, "Gender should not be empty");
                return;
            } else if (Email.equals("")) {
                JOptionPane.showMessageDialog(null, "Email should not be empty");
                return;
            } else if (marital.equals("")) {
                JOptionPane.showMessageDialog(null, "Marital status  should not be empty");
                return;
            } else if (Address.equals("")) {
                JOptionPane.showMessageDialog(null, "Address should not be empty");
                return;
            } else if (City.equals("")) {
                JOptionPane.showMessageDialog(null, "City should not be empty");
                return;
            } else if (Salary.equals("")) {
                JOptionPane.showMessageDialog(null, "Salary should not be empty");
                return;
            }
            try {
                Conn conn = new Conn();
                String query = "INSERT INTO Employee_details values('" + Name + "','" + Father_Name + "','" + Phone_No + "','" + Gender + "','" + Email + "','" + marital + "','" + Address + "','" + City + "','" + Salary + "')";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Employee added successfully.");
                setVisible(false);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }else if(ae.getSource()==cancel){
            setVisible(false);
        }

    }

    public static void main(String[] args) {

        new AddEmployee();
    }
}
