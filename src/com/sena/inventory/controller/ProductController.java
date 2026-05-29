package com.sena.inventory.controller;

import com.sena.inventory.model.Product;
import com.sena.inventory.model.ProductDAO;

import java.util.List;

/**
 * Clase Controlador que intermedia entre la Vista (GUI) y el Modelo (DAO).
 */
public class ProductController {
    
    private ProductDAO productDAO;

    public ProductController() {
        // Inicializa el DAO
        this.productDAO = new ProductDAO();
    }

    // Llama al metodo de insertar del DAO
    public boolean addProduct(String name, double price, int stock) {
        Product newProduct = new Product(name, price, stock);
        return productDAO.insertProduct(newProduct);
    }

    // Llama al metodo de listar del DAO
    public List<Product> listProducts() {
        return productDAO.getAllProducts();
    }

    // Llama al metodo de actualizar del DAO
    public boolean updateProduct(int id, String name, double price, int stock) {
        Product updatedProduct = new Product(id, name, price, stock);
        return productDAO.updateProduct(updatedProduct);
    }

    // Llama al metodo de eliminar del DAO
    public boolean deleteProduct(int id) {
        return productDAO.deleteProduct(id);
    }
}
