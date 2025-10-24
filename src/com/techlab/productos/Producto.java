package com.techlab.productos;

public class Producto {
    //private para que el usuario no pueda ingresar al dato si no es con getters o setters
    private static int IdContador = 1;

    private int id;
    private String nombre;
    private double precio;
    private int stock;

    //constructor
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;

        //id única autoincremental
        id = IdContador;
        IdContador++;
    }

    // Constructor de pedido solicitado
    // La Id es personalizada y no autoincremnetal
    public Producto(int id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    //Metodos
    public String toString() {
    /*
    String formato:
    dejar un espacio
    String
    decimal
    decimal solo con 2 numeros decimales
    entero
    */
        return String.format("ID: %d I Nombre: %s I Precio %.2f I Stock; %d", id, nombre, precio, stock);
    }
//getters y setters
    public int getId(){
        return  id;
    }
    public String getNombre(){
        return  nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public double getPrecio(){
        return  precio;
    }
    public void setPrecio(double precio){
        this.precio = precio;
    }
    public int getStock(){
        return  stock;
    }
    public void setStock(int stock){
        this.stock = stock;
    }

    public void reducirStock (int cantidad){
        stock -= cantidad;
    }
    public double precioTotal() {
        return  precio * stock;
    }
}