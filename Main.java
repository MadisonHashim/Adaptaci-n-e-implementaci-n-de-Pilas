package com.uthh.edd.unidad2.listas.Unidad2.Pilas;

import java.util.Scanner;

/**
 * Clase de prueba de la pila LIFO mediante un menú de opciones.
 * @author Madison Hashim Vazquez Bautista
 */
public class Main {

    /**
     * Ejecuta las operaciones de la pila.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Pila<Integer> pila = new Pila<>();

        int opcion;
        int valor;

        do {
            System.out.println("\n====== MENÚ PILA LIFO ======");
            System.out.println("1. Insertar elemento");
            System.out.println("2. Eliminar elemento");
            System.out.println("3. Consultar tope");
            System.out.println("4. Verificar si está vacía");
            System.out.println("5. Mostrar tamaño");
            System.out.println("6. Salir");
            System.out.println("============================");

            System.out.print("Seleccione una opción: ");

            if (!entrada.hasNextInt()) {
                System.out.println("Ingrese una opción válida.");
                entrada.next();
                opcion = 0;
                continue;
            }

            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el número: ");

                    if (entrada.hasNextInt()) {
                        valor = entrada.nextInt();
                        pila.push(valor);
                        System.out.println("Elemento insertado: " + valor);
                    } else {
                        System.out.println("Ingrese un número entero.");
                        entrada.next();
                    }
                    break;

                case 2:
                    try {
                        System.out.println("Elemento eliminado: "
                                + pila.pop());
                    } catch (IllegalStateException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 3:
                    try {
                        System.out.println("Tope de la pila: "
                                + pila.peek());
                    } catch (IllegalStateException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("Pila vacía: " + pila.isEmpty());
                    break;

                case 5:
                    System.out.println("Tamaño de la pila: " + pila.size());
                    break;

                case 6:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opción no válida.");
                    break;
            }

        } while (opcion != 6);

        entrada.close();
    }
}