package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/smtcontrol";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "Eliza14161703+";

    public static Connection conectar() {

        Connection conexion = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver"); // 👈 IMPORTANTE

            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);

            System.out.println("Conexión exitosa con la base de datos.");

        } catch (ClassNotFoundException e) {

            System.out.println("Error: Driver MySQL no encontrado.");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("Error al conectar con la base de datos.");
            e.printStackTrace();

        }

        return conexion;
    }

    public static void main(String[] args) {
        conectar();
    }
}