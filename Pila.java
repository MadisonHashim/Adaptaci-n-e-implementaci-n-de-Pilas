package com.uthh.edd.unidad2.listas.Unidad2.Pilas;

/**
 * Implementa una pila mediante nodos enlazados.
 * @author Madison Hashim Vazquez Bautista
 * @param <T> tipo de dato almacenado
 */
public class Pila<T> {
    private Nodo<T> tope;
    private int tamanio;

    public Pila() {
        this.tope = null;
        this.tamanio = 0;
    }

    /**
     * Inserta un elemento en el tope de la pila.
     * @param valor dato que se desea insertar
     */
    public void push(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        nuevo.setSiguiente(tope); // Apunta al antiguo tope
        tope = nuevo; // Se convierte en el nuevo tope
        tamanio++;
    }

    /**
     * Elimina y devuelve el elemento del tope.
     * @return valor eliminado
     * @throws IllegalStateException si la pila está vacía
     */
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }

        T valor = tope.getDato();
        tope = tope.getSiguiente(); // El segundo nodo pasa a ser el tope
        tamanio--;
        return valor;
    }

    /**
     * Consulta el elemento del tope sin eliminarlo.
     * @return valor del tope
     * @throws IllegalStateException si la pila está vacía
     */
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }

        return tope.getDato();
    }

    /**
     * Verifica si la pila está vacía.
     * @return true si está vacía, false en caso contrario
     */
    public boolean isEmpty() {
        return tope == null;
    }

    /**
     * Obtiene la cantidad de elementos de la pila.
     * @return tamaño de la pila
     */
    public int size() {
        return tamanio;
    }
}