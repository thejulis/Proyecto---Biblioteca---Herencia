package com.castillo;

import java.util.ArrayList;
import java.util.List;


public class Biblioteca {

    private List<Recurso> inventario;
    
    public Biblioteca() {
        inventario = new ArrayList<>();
    }

    public void registrarRecurso(Recurso r) {
        inventario.add(r);
        System.out.println("Recurso agregado exitosamente");
    }

    public Recurso buscarPorId(String id) {
        for (Recurso r : inventario) {
            if (r.getId().equalsIgnoreCase(id)) {
                return r;
            }
        }
        return null;
    }
    
    public void mostrarInventario() {
        System.out.println("\n          INVENTARIO        ");
        for (Recurso r :inventario) {
            r.mostrarFichaTecnica();
        }
    }
}