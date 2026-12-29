package DATOS;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class dConexion_base {
	//creamos una variable estatica usable en todo el proyecto la cual solo sera modificada una vez por el final;
	private static final String URL = "jdbc:mysql://localhost:3306/tienda";
	//contrASEÑA,credencial
	private static final String USER = "root";
	
	private static final String PASSWORD ="6010527rpl";
	
	//Metodo de conexion+como tal es el armado de la conexion que se usara para mandar a la base de datos
	/*Como tal armar y cargar a un objeto para que se identifique con sql para buscar su base de datos o cargar este mismo con 
	 * los datos que le metimos como variables str*/
	public static Connection conectar() throws SQLException{
			Connection conexion = DriverManager.getConnection(URL,USER,PASSWORD);
			return conexion;
	};
}
