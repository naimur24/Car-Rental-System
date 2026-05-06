import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Frontpage extends JFrame implements ActionListener {

    Frontpage() {
        setLayout(null);

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icones/AdobeStock.jpeg"));
        JLabel image = new JLabel(i1);
        image.setBounds(0, 0, 1530, 600);
        add(image);

        JLabel textonphoto = new JLabel("Car Rental System");
        textonphoto.setBounds(70, 250, 400, 60);
        textonphoto.setForeground(Color.WHITE);
        textonphoto.setFont(new Font("serif", Font.PLAIN, 50));
        image.add(textonphoto);

        JLabel textonphoto1 = new JLabel("FIND THE RIGHT");
        textonphoto1.setBounds(150, 305, 400, 60);
        textonphoto1.setForeground(Color.WHITE);
        textonphoto1.setFont(new Font("serif", Font.ITALIC, 27));
        image.add(textonphoto1);

        JLabel textonphoto2 = new JLabel("CAR FOR YOU.");
        textonphoto2.setBounds(150, 340, 400, 60);
        textonphoto2.setForeground(Color.WHITE);
        textonphoto2.setFont(new Font("serif", Font.ITALIC, 27));
        image.add(textonphoto2);

        JLabel textonphoto3 = new JLabel("We have more then thousand cars");
        textonphoto3.setBounds(150, 390, 400, 60);
        textonphoto3.setForeground(Color.WHITE);
        textonphoto3.setFont(new Font("serif", Font.ITALIC, 20));
        image.add(textonphoto3);

        JLabel textonphoto4 = new JLabel("for you to choose.");
        textonphoto4.setBounds(150, 420, 400, 60);
        textonphoto4.setForeground(Color.WHITE);
        textonphoto4.setFont(new Font("serif", Font.ITALIC, 20));
        image.add(textonphoto4);

        JButton next = new JButton("Next >> ");
        next.setBounds(1300, 450, 100, 30);
        next.setBackground(Color.DARK_GRAY);
        next.setForeground(Color.WHITE);
        next.addActionListener(this);
        image.add(next);


        setSize(1530, 600);
        setVisible(true);
        setLocation(5, 50);

        while(true)
        {
            textonphoto1.setVisible(false);
            try{
                Thread.sleep(500);
            }catch (Exception e){
                e.printStackTrace();
            }textonphoto1.setVisible(true);
            try{
                Thread.sleep(500);
            }catch (Exception e){
                e.printStackTrace();
            }


            textonphoto2.setVisible(false);
            try{
                Thread.sleep(500);
            }catch (Exception e){
                e.printStackTrace();
            }textonphoto2.setVisible(true);
            try{
                Thread.sleep(500);
            }catch(Exception e){
                e.printStackTrace();
            }
        }

    }

    public void actionPerformed  (ActionEvent ae)
    {
        setVisible(false);
        new Login();
    }

    public static void main (String[] args){

            new Frontpage();
        }

}
