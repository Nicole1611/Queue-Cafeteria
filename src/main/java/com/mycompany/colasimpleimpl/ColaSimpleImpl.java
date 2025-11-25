/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.colasimpleimpl;

/**
 *
 * @author User
 */
public class ColaSimpleImpl {
    public static void main(String[] args) {
        Cola<String> colaCafeteria = new Cola<>();

        colaCafeteria.enqueue("Ana");
        colaCafeteria.enqueue("Luis");
        colaCafeteria.enqueue("Carla");

        colaCafeteria.mostrar(); 

        System.out.println("Atendido: " + colaCafeteria.dequeue()); 

        System.out.println("Siguiente: " + colaCafeteria.peek());   

        colaCafeteria.enqueue("Mateo");

        colaCafeteria.mostrar();
        System.out.println("Tamano cola: " + colaCafeteria.size()); 
        System.out.println("Cola vacia: " + colaCafeteria.isEmpty());
    }
}


