package com.techlab;

import com.techlab.excepciones.NumeroInvalidoException;
import com.techlab.pedidos.Pedido;
import com.techlab.productos.Producto;
import com.techlab.servicios.ProductoService;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado  = new Scanner(System.in);
        int opcion;

        List< Producto> productos = new ArrayList<>();
        Pedido pedido = new Pedido();
        ProductoService servicio = new ProductoService();

        do {//mostrar las opciones
            System.out.println("""
                    1 Agregar Producto
                    2 Listar Productos
                    3 Buscar Producto
                    4 Actualizar Productos
                    5 Eliminar producto
                    6 Crear Pedido
                    7 Listar Pedidos
                    8 Salir
                    """);

                          //elegir un numero valido
            while (true) {
                opcion = Utilidad.numeroIntValido(teclado, "elija una opcion: ");
                try {
                    // validar la opcion que no sea incorrecta
                    if (opcion < 1 || opcion > 8) {
                        throw new NumeroInvalidoException("opcion invalida");
                    }
                    break;
                } catch (NumeroInvalidoException e) {
                    System.out.println("opción invalida");
                }
            }

            switch (opcion) {
                case 1:
                    servicio.agregarProducto(teclado, productos);
                    break;
                case 2:
                    servicio.listarProductos(productos);
                    break;
                case 3:
                    servicio.buscarProductoPorId(teclado, productos);
                    break;
                case 4:
                    servicio.actualizarProducto(teclado,productos);
                    break;
                case 5:
                    servicio.eliminarProductoPorId(teclado,productos);
                    break;
                case 6:
                    servicio.crearPedido(teclado,productos, pedido);
                    break;
                case 7:
                    servicio.listarPedido(pedido);
                    break;
                case 8: //Salir
                    break;
            }
        } while (opcion != 8);
    }
}
