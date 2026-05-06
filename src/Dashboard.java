import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Dashboard extends JFrame implements ActionListener {

    JMenu m2;
    JMenuItem addEmployee,addCar,addDriver,carManagement;
    Dashboard()
    {
        setLayout(null);

        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icones/wheel.jpg"));
        Image i2=i1.getImage().getScaledInstance(1440,625,Image.SCALE_DEFAULT);
        ImageIcon i3=new ImageIcon(i2);
        JLabel image=new JLabel(i3);
        image.setBounds(0,0,1440,625);
        add(image);

        JMenuBar mb= new JMenuBar();
        mb.setBounds(0,0,1440,30);
        image.add(mb);

        JMenu m1=new JMenu("Car Management");
        m1.setBackground(Color.lightGray );
        mb.add(m1);

        carManagement=new JMenuItem("Manage All");
        carManagement.addActionListener(this);
        m1.add(carManagement);

        m2=new JMenu("ADMIN");
        mb.add(m2);

        addEmployee=new JMenuItem("Add Employee");
        addEmployee.addActionListener(this);
        m2.add(addEmployee);

        addCar=new JMenuItem("Add Cars");
        addCar.addActionListener(this);
        m2.add(addCar);

        addDriver=new JMenuItem("Add Driver");
        addDriver.addActionListener(this);
        m2.add(addDriver);

        setSize(1440,625);
        setVisible(true);
        setLocation(70,100);
        getContentPane().setBackground(Color.WHITE);


    }
    public void actionPerformed (ActionEvent ae)
    {
        if(ae.getActionCommand().equals("Add Cars")){
            new AddCars();
        }
        else if (ae.getActionCommand().equals("Add Employee")){
            new AddEmployee();
        } else if (ae.getActionCommand().equals("Add Driver")) {
            new AddDriver();
        } else if (ae.getActionCommand().equals("Manage All")) {
            new CarManagement();
        }
    }

    public static void main(String[] args) {
        new Dashboard();
    }
}
