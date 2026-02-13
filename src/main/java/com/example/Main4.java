package com.example;

import java.util.Scanner;

// Pedir por teclado el nombre de un proveedor 
// Borrarlo de la BD
// Usa DAO y buenas practicas

public abstract class Main4 {
    static String leerNombreProveedorPorTeclado(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Inserta el nombre del proveedor a borrar: ");
        String nombre = sc.nextLine();
        sc.close();
        return nombre;
    }

    public static void main(String[] args) {
        String nombre = leerNombreProveedorPorTeclado();
        ProveedorDAO dao = new ProveedorDAO();
        dao.borrarProveedorPorNombre(nombre);

    }
}
