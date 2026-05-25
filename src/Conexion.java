import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    public static void main(String[] args) {

        String url = "jdbc:mysql://192.168.1.142:3306/levelup_arcade";
        String user = "marcos";
        String password = "pasword123";

        try {
            Connection conexion = DriverManager.getConnection(url, user, password);

            System.out.println("Conexión realizada correctamente");

            conexion.close();

        } catch (SQLException e) {

            System.out.println("Error de conexión");
            e.printStackTrace();
        }
    }
}