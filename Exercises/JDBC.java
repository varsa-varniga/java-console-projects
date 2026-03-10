import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBC{

    public static void main (String args[]) { 

        String url = "jdbc:mysql://localhost:3306/practice";
        String username = "varniga";
        String password = "KarpagaVriksham10";

        try{

           Class.forName("com.mysql.cj.jdbc.Driver");

           Connection con = DriverManager.getConnection(url,username,password);
           System.out.println("Connection eshtablished between java and SQL");
           con.close();
        }
        catch(SQLException e){
            e.printStackTrace();
        }
        catch(ClassNotFoundException c){
            System.out.println("MYSQL JDBC DRIVER class not found");
            c.printStackTrace();
        }
        

    }
}
