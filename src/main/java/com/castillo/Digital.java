package com.castillo;

public class Digital extends Recurso {

    private String formato;
    private double tamaño;

    public Digital(String id, String titulo,String formato, double tamaño) {
        super(id, titulo);
        this.formato = formato;
        this.tamaño = tamaño;
    }

    @Override
    public void mostrarFichaTecnica() {
        System.out.println("--------------------------------");
        System.out.println("[ DIGITAL ] ID: " + getId());
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Estado: " + (isDisponible() ? "Disponible" : "Prestado"));
        System.out.println("Formato: " + formato);
        System.out.println("Tamaño: " + tamaño + " MB");
    }
}