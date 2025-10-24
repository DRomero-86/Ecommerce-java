    package com.techlab.servicios;

    import com.techlab.Utilidad;
    import com.techlab.excepciones.IdNoEncontradaException;
    import com.techlab.pedidos.Pedido;
    import com.techlab.productos.Producto;
    import java.util.List;
    import java.util.Scanner;

    public class ProductoService {

        //Agregar producto
        public void agregarProducto(Scanner teclado, List<Producto> productos) {
            Utilidad.dejarEspacios(30);
            System.out.println("********** Agregar producto ********** ");

            System.out.println("Datos de nuevo producto");
            System.out.println("Nombre: ");
            String nombre = teclado.nextLine();
            double precio = Utilidad.numeroDoublePositivo(teclado, "precio: ");
            int stock = Utilidad.numeroIntPositivo(teclado, "stock: ");

            Producto producto = new Producto(nombre, precio, stock);
            productos.add(producto);
        }

        public void listarProductos(List<Producto> productos) {
            Utilidad.dejarEspacios(30);
            System.out.println("********** Lista de producto ********** ");

            for (Producto p : productos) {
                System.out.println(p.toString());
            }
        }

                            //Buscar productos
        //Void porque no retorna nada solo hace su trabajo
        public void buscarProductoPorId(Scanner teclado, List<Producto> productos) {
            Utilidad.dejarEspacios(30);
            System.out.println("********** Buscar producto por ID ********** ");

            int posicion = Utilidad.posicionId(teclado,productos);

            if (posicion >= 0){
                System.out.println(productos.get(posicion).toString());
            }
        }

                                //ACTUALIZAR PRODUCTO
        public void actualizarProducto(Scanner teclado, List<Producto> productos) {
            Utilidad.dejarEspacios(30);
            System.out.println("********** Actualizar producto por ID ********** \n");

            int posicion = Utilidad.posicionId(teclado,productos);
           if (posicion >=0) {
               System.out.println("Esta por actualizar el producto:");
               System.out.println(productos.get(posicion).toString());
               System.out.println("\n Ingrese los nuevos valores");

               //Ingresar los nuevos valores del producto
               String nombre = teclado.nextLine();
               double precio = Utilidad.numeroDoublePositivo(teclado, "precio: ");
               int stock = Utilidad.numeroIntPositivo(teclado, "stock: ");

               //Actualizar los valores del producto
                productos.get(posicion).setNombre(nombre);
                productos.get(posicion).setPrecio(precio);
                productos.get(posicion).setStock(stock);
           }
        }

                            //ELiminar un producto
        public void eliminarProductoPorId(Scanner teclado, List<Producto>productos){
            Utilidad.dejarEspacios(30);
            System.out.println("********** Eliminar producto por ID ********** \n");
            int posicion = Utilidad.posicionId(teclado, productos);

            String opcion;
            if (posicion >=0){
                System.out.println("Esta por eliminar el producto: ");
                System.out.println(productos.get(posicion).toString());

                System.out.println("\n Confirmar SI/NO");
                opcion = teclado.nextLine();

                if (opcion.equalsIgnoreCase("si")){
                    productos.remove(posicion);
                } else if (opcion.equalsIgnoreCase("no")){
                    System.out.println("se ha cancelado la eliminacion del producto");
                } else {
                    System.out.println("la opcion ingresada no es valida");
                }
            }
        }

                             //CREAR PEDIDO
        public void crearPedido(Scanner teclado, List<Producto>productos,Pedido pedido) {
            Utilidad.dejarEspacios(30);
            System.out.println("********** Crear Pedido ********** \n");

            int stock;
            // 1.Pedir id del producto
            int posicion = Utilidad.posicionId(teclado, productos);

            if (posicion >= 0) {
                System.out.println("\n Producto solicitado: ");
                System.out.println(productos.get(posicion).toString());

                // 2.Manejar stock
                stock = Utilidad.numeroIntPositivo(teclado, "stock Solicitado: ");

                // Si el stock es 0, regresar
                if (stock == 0) {
                    System.out.println("No se puede solicitar la cantidad 0 de producto");
                    return;
                }

                // Si el stock pedido es mayor que el disponible, regresar
                if (stock > productos.get(posicion).getStock()) {
                    System.out.println("\n No hay stock suficiente");
                    return;
                }


                // Si el stock es correcto, manejar sus cantidades
                // Reducir el stock disponible del producto;
                productos.get(posicion).reducirStock(stock);

                // Creamos el producto en la lista de pedidos
                int id = productos.get(posicion).getId();
                String nombre = productos.get(posicion).getNombre();
                double precio = productos.get(posicion).getPrecio();

                Producto producto = new Producto(id, nombre, precio, stock);

                pedido.agregarProducto(producto);

            }

        }

        // LISTAR PEDIDOS
        public void listarPedido(Pedido pedido){
            Utilidad.dejarEspacios(30);
            System.out.println("********** LISTA DE PEDIDOS ********** \n");

            //Si la lista esta vacia, Regresamos
            if (pedido.getProductos().isEmpty()) {
                System.out.println("La lista de pedidos se encuentra vacia");
            }

            double  total = 0;
            //Mostrar Productos del pedido
            for (Producto p : pedido.getProductos()){
                System.out.println(p.toString());
                total += p.precioTotal();
            }
        }

   }
