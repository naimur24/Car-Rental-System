import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class AddCars extends JFrame implements ActionListener {

    JTextField Car_RegTextField,carNameTextField,carmodelTextField,priceTextField,carNOTextField;
    JComboBox availableCombo;
    JButton add,cancel;
    AddCars()
    {
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icones/images.jpg"));
        Image i2=i1.getImage().getScaledInstance(280,350,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(475, 70, 280, 350);
        add(image);

        JLabel PersonalDetail=new JLabel(" Car Details");
        PersonalDetail.setBounds(100,50,500,30);
        PersonalDetail.setFont(new Font("Raleway",Font.BOLD,26));
        add(PersonalDetail);

        JLabel Car_Reg=new JLabel("Car_Reg. No :");
        Car_Reg.setBounds(100,110,200,30);
        Car_Reg.setFont(new Font("Raleway",Font.BOLD,20));
        add(Car_Reg);

        Car_RegTextField=new JTextField();
        Car_RegTextField.setBounds(250,110,200,30);
        Car_RegTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(Car_RegTextField);

        JLabel carName=new JLabel("Car Name :");
        carName.setBounds(100,155,200,30);
        carName.setFont(new Font("Raleway",Font.BOLD,20));
        add(carName);

        carNameTextField=new JTextField();
        carNameTextField.setBounds(250,160,200,30);
        carNameTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(carNameTextField);

        JLabel model=new JLabel("Model :");
        model.setBounds(100,200,200,30);
        model.setFont(new Font("Raleway",Font.BOLD,20));
        add(model);

        carmodelTextField=new JTextField();
        carmodelTextField.setBounds(250,200,200,30);
        carmodelTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(carmodelTextField);

        JLabel price=new JLabel("Price per Day :");
        price.setBounds(100,245,200,30);
        price.setFont(new Font("Raleway",Font.BOLD,20));
        add(price);

        priceTextField=new JTextField();
        priceTextField.setBounds(250,250,200,30);
        priceTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(priceTextField);

        JLabel available=new JLabel("Available :");
        available.setBounds(100,300,200,30);
        available.setFont(new Font("Raleway",Font.BOLD,20));
        add(available);

        String availableOptions[] = {"YES","NO"};
        availableCombo=new JComboBox(availableOptions);
        availableCombo.setBounds(250,300,200,30);
        availableCombo.setFont(new Font("Raleway",Font.PLAIN,16));
        availableCombo.setBackground(Color.WHITE);
        add(availableCombo);

        JLabel carNO=new JLabel("Car no :");
        carNO.setBounds(100,350,350,30);
        carNO.setFont(new Font("Raleway",Font.BOLD,20));
        add(carNO);

        carNOTextField=new JTextField();
        carNOTextField.setBounds(250,350,200,30);
        carNOTextField.setFont(new Font("Raleway",Font.PLAIN,16));
        add(carNOTextField);

        add=new JButton("Add Car");
        add.setBounds(100,440,100,25);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add.addActionListener(this);
        add(add);

        cancel=new JButton("Cancel");
        cancel.setBounds(300,440,100,25);
        cancel.setBackground(Color.BLACK);
        cancel.setForeground(Color.WHITE);
        cancel.addActionListener(this);
        add(cancel);

        setSize(800,600);
        setVisible(true);
        setLocation(350,10);
    }

    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==add){

            String car_reg_No=Car_RegTextField.getText();
            String car_name=carNameTextField.getText();
            String car_model=carmodelTextField.getText();
            String Price_per_Day=priceTextField.getText();
            String Available=(String) availableCombo.getSelectedItem();
            String car_no=carNOTextField.getText();

            if(car_reg_No.equals("")){
                JOptionPane.showMessageDialog(null,"Registration no. should not be empty");
                return;
            }
            if(car_name.equals("")){
                JOptionPane.showMessageDialog(null,"Car name should not be empty");
                return;
            }
            if(car_model.equals("")){
                JOptionPane.showMessageDialog(null,"Car model should not be empty");
                return;
            }
            if(Price_per_Day.equals("")){
                JOptionPane.showMessageDialog(null,"Price must be required.");
                return;
            }
            if(Available.equals("")){
                JOptionPane.showMessageDialog(null," Must be chose one.");
                return;
            }

            try{
                Conn conn=new Conn();
                String query="insert into Add_cars values('"+car_reg_No+"','"+car_name+"','"+car_model+"','"+Price_per_Day+"','"+Available+"','"+car_no+"')";
                conn.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Car added successfully.");
                setVisible(false);

            }catch(Exception e){
                e.printStackTrace();
            }
        } else if(ae.getSource()==cancel){
            setVisible(false);
        }

    }

    public static void main(String[] args) {

        new AddCars();
    }
}
