package com.techlab;

import com.techlab.excepciones.IdNoEncontradaException;
import com.techlab.excepciones.NumeroInvalidoException;
import com.techlab.productos.Producto;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;


public class Utilidad {

    //Elegir Un Int Válido
    public static int numeroIntValido(Scanner teclado, String mensaje) {
        int numero;

        while (true) {
            try {
                System.out.print(mensaje);
                numero = teclado.nextInt();
                teclado.nextLine(); //Limpiamos el teclado para evitar que el nextInt siga leyendo
                break;
            } catch (InputMismatchException e) {
                System.out.print("El numero ingresado no es valido\n");
                teclado.nextLine();
            }
        }
        return numero;
    }

    //Elegir un Double Válido
    public static double numeroDoubleValido(Scanner teclado, String mensaje) {
        double numero;


        while (true) {
            try {
                System.out.println(mensaje);
                numero = teclado.nextDouble();
                teclado.nextLine();
                break;
            } catch (InputMismatchException e) {
                System.out.println("El numero no es valido \n");
                teclado.nextLine();
            }
        }
        return numero;
    }

    // Elegir un Double Positivo
    public static double numeroDoublePositivo(Scanner teclado, String mensaje) {

        double numero;

        while (true) {
            try {
                numero = numeroDoubleValido(teclado, mensaje);
                if (numero < 0) {
                    throw new NumeroInvalidoException("el numero no puede ser negativo\n");
                }
                break;
            } catch (NumeroInvalidoException e) {
                System.out.println("ingrese un numero positivo\n");
            }
        }
        return numero;
    }


    //Elegir un Int Positivo
    public static int numeroIntPositivo(Scanner teclado, String mensaje) {
        int numero;

        while (true) {
            try {
                numero = numeroIntValido(teclado, mensaje);
                if (numero < 0) {
                    throw new NumeroInvalidoException("el numero no puede ser negativo\n");
                }
                break;
            } catch (NumeroInvalidoException e) {
                System.out.println("ingrese un numero positivo");
            }
        }
        return numero;
    }


    //Dejar espacios
    public static void dejarEspacios(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            System.out.println();
        }
    }

    public static int posicionProductoId(int id, List<Producto> productos) {

        // Si la Id existe devolver la posicion de productos donde se encuentre
        // Si la ID no existe, devolver -1

        //verifico si la lista esta vacia devolver -1
        if (productos.isEmpty()) {
            return -1;
        }
        // si la ID es O devolver -1
        if (id == 0) {
            return -1;
        }

        // Buscar producto por su Id, si exite devolver l aposicion en lalistad de productos
        for (int i = 0; i < productos.size(); i++) {
            if (productos.get(i).getId() == id) {
                return i;
            }
        }
        //Si no encontro devolver -1
        return -1;
    }

    public static int posicionId(Scanner teclado, List<Producto>productos) {
        //Verifico si la lista esta vacia SINO REGRESA
        if (productos.isEmpty()) {
            System.out.println("La lista de productos está vacia");
            return -2;
        }
        int id = Utilidad.numeroIntPositivo(teclado, "Ingrese la ID solicitada");

        if (Utilidad.posicionProductoId(id,productos) == -1){
            System.out.println("No existe un producto com la ID solicitada");
            return -1;

        }

        return Utilidad.posicionProductoId(id,productos);
    }
}

