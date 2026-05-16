package com.castillo;

public class Libro extends Recurso {

    private String autor;
    private int paginas;

    public Libro(String id, String titulo,String autor, int paginas) {
        super(id, titulo);
        this.autor = autor;
        this.paginas = paginas;
    }

    @Override
    public void mostrarFichaTecnica() {
        System.out.println("--------------------------------");
        System.out.println("[ LIBRO ] ID: " + getId());
        System.out.println("Titulo: " + getTitulo());
        System.out.println("Estado: " + (isDisponible() ? "Disponible" : "Prestado"));
        System.out.println("Autor: " + autor);
        System.out.println("Paginas: " + paginas);
    }
}