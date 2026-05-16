package com.castillo;

public class Main {
    public static void main(String[] args) {
        
        Biblioteca miBiblioteca = new Biblioteca();

        Libro libro1 = new Libro("L001","Cien años de soledad","Gabriel Garcia Marquez",471);
        Revista revista1 = new Revista("R001","National Geographic","Mayo",245);
        Digital digital1 = new Digital("D001","Java Basico","PNG",15.5);

        miBiblioteca.registrarRecurso(libro1);
        miBiblioteca.registrarRecurso(revista1);
        miBiblioteca.registrarRecurso(digital1);

        miBiblioteca.mostrarInventario();

        System.out.println("\nBuscando recurso L001...\n");
        Recurso encontrado = miBiblioteca.buscarPorId("L001");
        if (encontrado != null) {
            System.out.println("Resultado encontrado:\n");
            encontrado.mostrarFichaTecnica();
        } else {
            System.out.println("Recurso no encontrado");
        }
    }
}