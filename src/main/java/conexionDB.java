import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexionDB {

    private static final String URL = "jdbc:mysql://localhost:3306/mysaasdb";
    private static final String USER = "root";
    private static final String PASSWORD = "12345678delunoalocho";

    private static Connection con = null;

    public conexionDB(){

        try{
            con = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conectado al DB con exito");
        }
        catch(SQLException e){
            System.out.println("ERROR AL CONECTAR A DB " + e.getMessage());
        }
    }

    public static Connection getConexion() {

        if (con == null) {
            new conexionDB();
        }

        return con;
    }
}
