
package pkg2.parcial;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

public class ConectarYCrearBD {
    public static void main(String[] args) {
        
String url = "jdbc:mysql://localhost:3306"; // URL base sin la base de datos
String usuario = "root";
String clave = "root"; 
String nombreBaseDatos = "mc-boliche";
String nombreTabla1 = "productos";
String nombreTabla2 = "pedidos";

Connection conexion = null;
Statement state = null;

try {
    // Conectar a MySQL sin especificar la base de datos
    conexion = DriverManager.getConnection(url + "?allowPublicKeyRetrieval=true&useSSL=false", usuario, clave);
    state = conexion.createStatement();
    
    // Crear la base de datos
    String sqlCrearBaseDatos = "CREATE DATABASE IF NOT EXISTS `" + nombreBaseDatos + "`";
    state.executeUpdate(sqlCrearBaseDatos);
    
    // Conectar a la base de datos recién creada
    conexion = DriverManager.getConnection(url + "/" + nombreBaseDatos + "?allowPublicKeyRetrieval=true&useSSL=false", usuario, clave);
    state = conexion.createStatement();

    // Crear tablas
    String sqlCrearTablaProductos = "CREATE TABLE IF NOT EXISTS `" + nombreTabla1 + "` ("
                                  + "idproducto INT NOT NULL PRIMARY KEY, "
                                  + "tipo VARCHAR(30) NOT NULL, "
                                  + "descripcion VARCHAR(30) NOT NULL, "
                                  + "precio DECIMAL(8, 2) NOT NULL"
                                  + ")";
    state.executeUpdate(sqlCrearTablaProductos);
    
    String sqlCrearTablaPedidos = "CREATE TABLE IF NOT EXISTS `" + nombreTabla2 + "` ("
                                  + "id INT NOT NULL AUTO_INCREMENT PRIMARY KEY, "
                                  + "fechapedido DATE NOT NULL, "
                                  + "horapedido TIME NOT NULL"
                                  + ")";
    state.executeUpdate(sqlCrearTablaPedidos);

} catch (SQLException ex) {
    JOptionPane.showMessageDialog(null, "Error al conectar a la base de datos", "ERROR", JOptionPane.ERROR_MESSAGE);
    Logger.getLogger(ConectarYCrearBD.class.getName()).log(Level.SEVERE, null, ex);
}

    }
}