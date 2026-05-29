package com.sena.inventory.model;

/**
 * Clase que representa la entidad Producto.
 * Cumple con el estandar de nombramiento PascalCase para clases.
 */
public class Product {
    
    // Variables de instancia en camelCase (estandar Java)
    private int id;
    private String name;
    private double price;
    private int stock;

    // Constructor vacio (buenas practicas)
    public Product() {
    }

    // Constructor con parametros para inicializar el objeto
    public Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // Constructor sin ID (usado para insercion, ya que la BD autoincrementa el ID)
    public Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // Metodos Getters y Setters en camelCase
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "Producto [ID=" + id + ", Nombre=" + name + ", Precio=" + price + ", Stock=" + stock + "]";
    }
}
