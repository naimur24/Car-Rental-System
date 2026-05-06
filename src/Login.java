import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;


public class Login extends JFrame implements ActionListener {

    JButton login,cancel;
    JTextField username,password;
    Login() {
        setLayout(null);

        ImageIcon i2 = new ImageIcon(ClassLoader.getSystemResource("icones/vector.jpg"));
        JLabel image = new JLabel(i2);
        image.setBounds(0, 0, 1000, 571);
        add(image);


        JLabel textUSername = new JLabel("Username : ");
        textUSername.setBounds(120, 170, 400, 30);
        textUSername.setForeground(Color.WHITE);
        textUSername.setFont(new Font("Raleway", Font.BOLD, 25));
        image.add(textUSername);

        username = new JTextField();
        username.setBounds(270, 173, 300, 30);
        username.setFont(new Font("sarif", Font.BOLD, 16));
        username.setBackground(Color.white);
        username.setForeground(Color.BLACK);
        image.add(username);

        JLabel textPassword = new JLabel("Password : ");
        textPassword.setBounds(120, 235, 400, 30);
        textPassword.setForeground(Color.WHITE);
        textPassword.setFont(new Font("Raleway", Font.BOLD, 25));
        image.add(textPassword);

        password = new JPasswordField();
        password.setBounds(270, 238, 300, 30);
        password.setFont(new Font("sarif", Font.BOLD, 22));
        password.setBackground(Color.WHITE);
        password.setForeground(Color.BLACK);
        image.add(password);

        login = new JButton(" Login ");
        login.setBounds(270,320,100,25);
        login.setBackground(Color.WHITE);
        login.setForeground(Color.BLACK);
        login.addActionListener(this);
        image.add(login);

        cancel = new JButton(" Cancel ");
        cancel.setBounds(465,320,100,25);
        cancel.setBackground(Color.WHITE);
        cancel.setForeground(Color.BLACK);
        cancel.addActionListener(this);
        image.add(cancel);

        setSize(1000, 625);
        setVisible(true);
        setLocation(300, 100);
        getContentPane().setBackground(Color.WHITE);

    }

    public void actionPerformed (ActionEvent ae)
    {

        if(ae.getSource()== login)
        {

            String user=username.getText();
            String pass=password.getText();

            try{
                Conn c=new Conn();
                String query="select * from login where username='"+user+"' and password='"+pass+"' ";
                ResultSet rs = c.s.executeQuery(query);

                if(rs.next())
                {
                    setVisible(false);
                    new Dashboard();

                } else {
                    JOptionPane.showMessageDialog(null,"Invalid username or password");
                    setVisible(false);
                }
            }catch(Exception e){
                e.printStackTrace();
            }
        }
        else if(ae.getSource()==cancel)
        {
            setVisible(false);
        }
    }

    public static void main(String[] args) {

        new Login();
    }
}