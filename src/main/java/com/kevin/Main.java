package com.kevin;

import com.kevin.estructuras.pila.Pila;

public class Main {

    public static void main(String[] args) {

        Pila pila = new Pila(5);

        System.out.println("Pila vacia:" + pila.isEmpty());

        pila.apilar(5);
        pila.apilar(3);
        pila.apilar(39);
        System.out.println("Tamaño de la pila: " + pila.tamano());
        System.out.println("Tope: " + pila.verTope());

        System.out.println("Desapilando: " + pila.desapilar());
        System.out.println("Nuevo tope: " + pila.verTope());

        pila.apilar(35);
        pila.apilar(39);
        pila.apilar(45);
        pila.apilar(45);
    }
}
