package com.kevin.estructuras.pila;

public class Pila {

    private final int[] elementos;
    private int tope;

    public Pila(int capacidad) {
        this.elementos = new int[capacidad];
        this.tope = -1; // pila vacia

    }

    public boolean isEmpty() {
        return tope == -1;
    }

    public boolean isFull() {
        System.out.println("El length es: " + elementos.length);
        System.out.println("Tope es: " + this.tope);
        return tope == elementos.length - 1;

    }

    public void apilar(int valor) {

        if (this.isFull()) {
            throw new RuntimeException("La pila se encuentra llena");
        }
        this.tope++;
        this.elementos[tope] = valor;

    }

    public int desapilar() {
        if (this.isEmpty()) {
            throw new RuntimeException("La pila se encuentra vacia");
        }

        int valor = this.elementos[tope];
        this.tope--;
        return valor;
    }

    public int tamano() {
        return this.tope + 1;
    }

    public int[] vaciarTodo() {
        return this.elementos;
    }

    public int verTope() {
        if (this.isEmpty()) {
            throw new RuntimeException("La pila se encuentra vacia");
        }
        return this.elementos[tope];
    }

}
