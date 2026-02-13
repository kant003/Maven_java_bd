package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/*
Muestra por pantalla todos los proveedores 
de la base de datos mysql almacen 
protocolo : jdbc:mysql
*/

public class Main2 {
    // TODO: Colocar estos datos en un archivo de configuración .env
    private static final String URL = "jdbc:mysql://localhost:3306/almacen";
    private static final String USER = "root";
    private static final String PASSWORD = "Ad1234";

    public static void main(String[] args) {
        // Conectarse a la bd
        try (
                Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
                Statement statement = con.createStatement()) {

            // Ejecutar una consulta
            String query = "select id_proveedor, nombre, ciudad from proveedores";
            ResultSet rs = statement.executeQuery(query);
            while (rs.next()) {
                int id = rs.getInt("id_proveedor");
                String name = rs.getString("nombre");
                String ciudad = rs.getString("ciudad");
                System.out.printf("%d : %s %s \n", id, name, ciudad);
            }

        } catch (Exception ex) {
            System.out.println("Error:" + ex);
        }

    }

}
