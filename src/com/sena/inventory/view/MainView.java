package com.sena.inventory.view;

import com.sena.inventory.controller.ProductController;
import com.sena.inventory.model.Product;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Vista principal usando Java Swing.
 * Interfaz grafica basica e intuitiva orientada a escritorio.
 */
public class MainView extends JFrame {

    private ProductController controller;
    
    // Componentes de la UI
    private JTextField txtName, txtPrice, txtStock, txtId;
    private JButton btnAdd, btnUpdate, btnDelete, btnClear;
    private JTable table;
    private DefaultTableModel tableModel;

    public MainView() {
        controller = new ProductController();
        initComponents();
        loadTableData(); // Cargar datos al iniciar
    }

    private void initComponents() {
        setTitle("Sistema de Gestion de Inventario SENA");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar en pantalla
        setLayout(new BorderLayout());

        // --- Panel Superior: Formulario ---
        JPanel panelForm = new JPanel(new GridLayout(5, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panelForm.add(new JLabel("ID (Solo para actualizar/eliminar):"));
        txtId = new JTextField();
        txtId.setEditable(false); // Se auto-llena al hacer clic en la tabla
        panelForm.add(txtId);

        panelForm.add(new JLabel("Nombre del Producto:"));
        txtName = new JTextField();
        panelForm.add(txtName);

        panelForm.add(new JLabel("Precio:"));
        txtPrice = new JTextField();
        panelForm.add(txtPrice);

        panelForm.add(new JLabel("Stock:"));
        txtStock = new JTextField();
        panelForm.add(txtStock);

        // --- Panel de Botones ---
        JPanel panelButtons = new JPanel();
        btnAdd = new JButton("Agregar");
        btnUpdate = new JButton("Actualizar");
        btnDelete = new JButton("Eliminar");
        btnClear = new JButton("Limpiar");

        panelButtons.add(btnAdd);
        panelButtons.add(btnUpdate);
        panelButtons.add(btnDelete);
        panelButtons.add(btnClear);

        panelForm.add(panelButtons);
        
        add(panelForm, BorderLayout.NORTH);

        // --- Panel Central: Tabla ---
        String[] columns = {"ID", "Nombre", "Precio", "Stock"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        
        // Listener para cuando se selecciona una fila
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {
                int row = table.getSelectedRow();
                txtId.setText(table.getValueAt(row, 0).toString());
                txtName.setText(table.getValueAt(row, 1).toString());
                txtPrice.setText(table.getValueAt(row, 2).toString());
                txtStock.setText(table.getValueAt(row, 3).toString());
            }
        });

        add(new JScrollPane(table), BorderLayout.CENTER);

        // --- Eventos de Botones ---
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = txtName.getText();
                    double price = Double.parseDouble(txtPrice.getText());
                    int stock = Integer.parseInt(txtStock.getText());
                    
                    if (controller.addProduct(name, price, stock)) {
                        JOptionPane.showMessageDialog(null, "Producto agregado con exito.");
                        clearForm();
                        loadTableData();
                    } else {
                        JOptionPane.showMessageDialog(null, "Error al agregar el producto.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Por favor ingrese valores validos en precio y stock.");
                }
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(txtId.getText());
                    String name = txtName.getText();
                    double price = Double.parseDouble(txtPrice.getText());
                    int stock = Integer.parseInt(txtStock.getText());
                    
                    if (controller.updateProduct(id, name, price, stock)) {
                        JOptionPane.showMessageDialog(null, "Producto actualizado con exito.");
                        clearForm();
                        loadTableData();
                    } else {
                        JOptionPane.showMessageDialog(null, "Error al actualizar.");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Seleccione un producto de la tabla.");
                }
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int id = Integer.parseInt(txtId.getText());
                    int confirm = JOptionPane.showConfirmDialog(null, "¿Seguro que desea eliminar el producto ID " + id + "?");
                    
                    if (confirm == JOptionPane.YES_OPTION) {
                        if (controller.deleteProduct(id)) {
                            JOptionPane.showMessageDialog(null, "Producto eliminado.");
                            clearForm();
                            loadTableData();
                        }
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Seleccione un producto de la tabla.");
                }
            }
        });

        btnClear.addActionListener(e -> clearForm());
    }

    // Recargar tabla desde Base de Datos
    private void loadTableData() {
        tableModel.setRowCount(0); // Limpiar tabla
        List<Product> products = controller.listProducts();
        for (Product p : products) {
            Object[] row = {p.getId(), p.getName(), p.getPrice(), p.getStock()};
            tableModel.addRow(row);
        }
    }

    // Limpiar campos de texto
    private void clearForm() {
        txtId.setText("");
        txtName.setText("");
        txtPrice.setText("");
        txtStock.setText("");
        table.clearSelection();
    }
}
