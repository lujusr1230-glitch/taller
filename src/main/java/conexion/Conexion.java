package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    private static final String URL = 
        "jdbc:mysql://blawbuiavcn7gahehyu6-mysql.services.clever-cloud.com:3306/blawbuiavcn7gahehyu6";
    
    private static final String USER = "uljzsf4ckw6qwblh";
    private static final String PASS = "PgY4lcl7dJNFlZleiQdQ";

    public static Connection conectar() {
        Connection cn = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            cn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("Conectado correctamente.");
        } catch (Exception e) {
            System.out.println("Error al conectar: " + e.getMessage());
        }
        return cn;
    }

	public Connection getConnection() {
		// TODO Auto-generated method stub
		return null;
	}
}