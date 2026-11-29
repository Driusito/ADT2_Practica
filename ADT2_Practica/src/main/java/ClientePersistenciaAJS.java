import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Set;

public class ClientePersistenciaAJS {
	private static final String URL = "jdbc:mysql://localhost:3306/hotelxxx";
	private static final String USER = "root";
	private static final String PASS = "root";
	
	
	public static int crearCliente(String nombre, String apellidos, String email, String dni, String clave) {
	    String sql = "INSERT INTO clientexxx (nombre, apellidos, email, dni, clave) VALUES (?, ?, ?, ?, ?)";

	    try (Connection cn = DriverManager.getConnection(URL, USER, PASS);
	         PreparedStatement query = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

	        query.setString(1, nombre);
	        query.setString(2, apellidos);
	        query.setString(3, email);
	        query.setString(4, dni);
	        query.setString(5, clave);

	        query.executeUpdate();

	        // Recupera el id autogenerado por MySQL más arriba
	        try (ResultSet rs = query.getGeneratedKeys()) {
	            if (rs.next()) {
	                return rs.getInt(1);
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return -1; // -1 indica que no se pudo crear
	}

	public static String leerCliente(int idCliente, String campo) {	    

	    String sql = "SELECT " + campo + " FROM clientexxx WHERE idCliente = ?";

	    try (Connection cn = DriverManager.getConnection(URL, USER, PASS);
	         PreparedStatement query = cn.prepareStatement(sql)) {

	        query.setInt(1, idCliente);

	        try (ResultSet rs = query.executeQuery()) {
	            if (rs.next()) {
	                return rs.getString(campo);
	            }
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return null; 
	}

	public static boolean actualizarCliente(int idCliente, String campo, String nuevoValor) {	    

	    String sql = "UPDATE clientexxx SET " + campo + " = ? WHERE idCliente = ?";

	    try (Connection cn = DriverManager.getConnection(URL, USER, PASS);
	         PreparedStatement query = cn.prepareStatement(sql)) {

	        query.setString(1, nuevoValor);
	        query.setInt(2, idCliente);

	        return query.executeUpdate() > 0;

	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}

	public static boolean eliminarCliente(int idCliente) {
	    String sql = "DELETE FROM clientexxx WHERE idCliente = ?";

	    try (Connection cn = DriverManager.getConnection(URL, USER, PASS);
	         PreparedStatement pstmt = cn.prepareStatement(sql)) {

	        pstmt.setInt(1, idCliente);

	        return pstmt.executeUpdate() > 0;

	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}
	public static boolean borrarRegistros() {
	    String sql = "TRUNCATE TABLE clientexxx";
	    try (Connection cn = DriverManager.getConnection(URL, USER, PASS);
	         Statement st = cn.createStatement()) {
	        st.executeUpdate(sql);
	        return true;
	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}
}
