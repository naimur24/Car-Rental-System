import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
public class Conn {

    Connection c;
    Statement s;
    Conn()
    {

        try{
        Class.forName("com.mysql.cj.jdbc.Driver");
        c=DriverManager.getConnection("jdbc:mysql://localhost:3306/car_rental_system","root","1413317112");
        s=c.createStatement();
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
