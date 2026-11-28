package com.uthh.edd.unidad2.listas.Unidad2.Pilas;

/**
 * Clase de prueba de la pila LIFO.
 * @author Madison Hashim Vazquez Bautista
 */
public class Main {

    /**
     * Ejecuta las pruebas de las operaciones de la pila.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Pila<Integer> pila = new Pila<>();

        System.out.println("=== Pila LIFO ===");
        System.out.println("Pila vacía: " + pila.isEmpty());

        // Insertar elementos
        pila.push(10);
        pila.push(20);
        pila.push(30);

        System.out.println("Elementos insertados: 10, 20, 30");
        System.out.println("Tamaño: " + pila.size());
        System.out.println("Pila vacía: " + pila.isEmpty());

        // Consultar el tope
        System.out.println("Tope: " + pila.peek());
        System.out.println("Tamaño después de peek: " + pila.size());

        // Eliminar elementos
        System.out.println("Eliminado: " + pila.pop());
        System.out.println("Eliminado: " + pila.pop());
        System.out.println("Eliminado: " + pila.pop());

        System.out.println("Tamaño: " + pila.size());
        System.out.println("Pila vacía: " + pila.isEmpty());

        // Comprobar una pila vacía
        try {
            pila.pop();
        } catch (IllegalStateException e) {
            System.out.println("pop: " + e.getMessage());
        }

        try {
            pila.peek();
        } catch (IllegalStateException e) {
            System.out.println("peek: " + e.getMessage());
        }
    }
}