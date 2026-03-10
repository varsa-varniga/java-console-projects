import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC{

    public static void main (String args[]) { 

        String url = "jdbc:mysql://localhost:3306/exercise";
        String username = "varniga";
        String password = "KarpagaVriksham@10";

        try{

           Class.forName("com.mysql.cj.jdbc.Driver");

           Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("Connection eshtablished between java and SQL");

           Statement stmt = con.createStatement();
           String sql1 = "INSERT INTO TASKS(ID,TASK_NAME,STATUS)VALUES(1,'Learn JDBC','PENDING')";
           String sql2 = "INSERT INTO TASKS(ID,TASK_NAME,STATUS)VALUES(2,'Practice Table creation and connection','COMPLETED')";
           stmt.executeUpdate(sql1);
           stmt.executeUpdate(sql2);


           System.out.println("Tasks inserted successfully");

           stmt.close();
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
