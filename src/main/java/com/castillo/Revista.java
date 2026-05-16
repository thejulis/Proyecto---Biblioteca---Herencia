package com.castillo;

public class Revista extends Recurso {
    
    private String mes;
    private int edicion;

    public Revista(String id, String titulo,String mes, int edicion) {
        super(id, titulo);
        this.mes = mes;
        this.edicion = edicion;
    }

    @Override
    public void mostrarFichaTecnica() {
        System.out.println("--------------------------------");
        System.out.println("[ REVISTA ] ID: " + getId());
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Estado: " + (isDisponible() ? "Disponible" : "Prestado"));
        System.out.println("Mes: " + mes);
        System.out.println("Edicion: " + edicion);
    }
}