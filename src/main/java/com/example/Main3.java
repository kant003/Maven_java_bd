package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Scanner;

public class Main3 {

    static Proveedor leerProveedorPorTeclado(){
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Nombre del proveedor: ");
        String nombre = sc.nextLine();

        System.out.print("Ciudad del proveedor: ");
        String ciudad = sc.nextLine();

        System.out.print("Teléfono del proveedor: ");
        String telefono = sc.nextLine();

        System.out.print("Email del proveedor: ");
        String email = sc.nextLine();

        sc.close();
        Proveedor proveedor = new Proveedor(nombre, ciudad, telefono, email);
        return proveedor;
    }

    public static void main(String[] args) {
        Proveedor proveedor = leerProveedorPorTeclado();
        ProveedorDAO dao = new ProveedorDAO();
        dao.insertarProveedor(proveedor);
              
        // Conectarnos a la BD
       
       


    }
}
