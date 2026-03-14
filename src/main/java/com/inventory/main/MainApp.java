package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // INSERT
        Product p1 = new Product("Laptop","Dell Laptop",55000,10);
        dao.saveProduct(p1);
        System.out.println("Product 1 inserted");

        Product p2 = new Product("Mouse","Wireless Mouse",500,50);
        dao.saveProduct(p2);
        System.out.println("Product 2 inserted");

        // RETRIEVE
        Product product = dao.getProduct(1);
        System.out.println("\nRetrieved Product:");
        System.out.println("ID: " + product.getId());
        System.out.println("Name: " + product.getName());
        System.out.println("Description: " + product.getDescription());
        System.out.println("Price: " + product.getPrice());
        System.out.println("Quantity: " + product.getQuantity());

        // UPDATE
        dao.updateProduct(1,60000,8);
        System.out.println("\nProduct updated");

        // DELETE
        dao.deleteProduct(2);
        System.out.println("\nProduct deleted");
    }
}