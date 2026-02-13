package com.example;

import java.sql.Statement;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

/*
Muestra por pantalla todos los empleados 
de la base de datos postgres centro_formacion 
*/

public class Main {
    // TODO: Colocar estos datos en un archivo de configuración .env
    private static final String URL = "jdbc:postgresql://localhost:5432/centro_formacion";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Ad1234";

    public static void main(String[] args) {
        // Conectarse a la bd
        try( 
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement statement = con.createStatement()
           )
        {
       
        // Ejecutar una consulta
        String query = "select id, nombre, apellido from empleado";
        ResultSet rs = statement.executeQuery(query);
        while(rs.next()){
            int id = rs.getInt("id");
            String name = rs.getString("nombre");
            String surname = rs.getString("apellido");
            System.out.printf("%d : %s %s \n", id, name, surname);
        }
        
        }catch(Exception ex){
            System.out.println("Error:"+ex);
        }

    }
}