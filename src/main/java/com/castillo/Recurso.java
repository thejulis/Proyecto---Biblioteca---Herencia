package com.castillo;

public class Recurso {
    
    private String id;
    private String titulo;
    private boolean disponible;

    public Recurso(String id, String titulo) {
        this.id = id;
        this.titulo = titulo;
        this.disponible = true;
    }

    public String getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void mostrarFichaTecnica() {
        System.out.println("--------------------------------");
        System.out.println("ID: " + id);
        System.out.println("Titulo: " + titulo);
        System.out.println("Estado: " + (disponible ? "Disponible" : "Prestado"));
    }
}