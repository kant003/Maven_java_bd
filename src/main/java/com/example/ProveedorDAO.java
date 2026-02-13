package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class ProveedorDAO {
    
    private static final String URL = "jdbc:mysql://localhost:3306/almacen";
    private static final String USER = "root";
    private static final String PASSWORD = "Ad1234";

    void insertarProveedor(Proveedor proveedor){
         String query = """
            insert into proveedores (nombre, ciudad, telefono, email) 
            values(?,?,?,?)
        """;

         try (
                Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
                PreparedStatement ps = con.prepareStatement(query)) {
         
            ps.setString(1, proveedor.getNombre());
            ps.setString(2, proveedor.getCiudad());
            ps.setString(3, proveedor.getTelefono());
            ps.setString(4, proveedor.getEmail());

            // Insertar el proveedor en la BD
            ps.executeUpdate();

        } catch (Exception ex) {
            System.out.println("Error:" + ex);
        }
    }
    void borrarProveedorPorNombre(String nombre){
        
    }
    void listarProveedor(){

    }
}
