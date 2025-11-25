/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.colasimpleimpl;

import java.util.ArrayList;
import java.util.List;

public class Cola<T> {

    private List<T> elementos;

    public Cola() {
        elementos = new ArrayList<>();
    }

    // Agregar (enqueue)
    public void enqueue(T dato) {
        elementos.add(dato);
    }

    // Eliminar el primero (dequeue)
    public T dequeue() {
        if (isEmpty()) {
            return null; // o lanzar excepción
        }
        return elementos.remove(0);
    }

    // Ver el primero sin eliminarlo
    public T peek() {
        if (isEmpty()) {
            return null;
        }
        return elementos.get(0);
    }

    // Saber si está vacía
    public boolean isEmpty() {
        return elementos.isEmpty();
    }

    // Tamaño de la cola
    public int size() {
        return elementos.size();
    }
    public String mostrar() {
    if (isEmpty()) {
        String vacia = "Cola vacía";
        System.out.println(vacia);
        return vacia;
    }

    String texto = "Frente -> [";

    for (int i = 0; i < elementos.size(); i++) {
        texto += elementos.get(i);
        if (i < elementos.size() - 1) {
            texto += ", ";
        }
    }

    texto += "] <- Final";
    System.out.println(texto);
    return texto;
}

}
