
package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // -------- INSERT (Only 4 Products) --------
        Product p1 = new Product("Laptop","Dell Laptop",55000,10);
        Product p2 = new Product("Mouse","Wireless Mouse",500,50);
        Product p3 = new Product("Keyboard","Mechanical Keyboard",2500,25);
        Product p4 = new Product("Monitor","LED Monitor",15000,12);

        dao.saveProduct(p1);
        dao.saveProduct(p2);
        dao.saveProduct(p3);
        dao.saveProduct(p4);

        System.out.println("4 Products inserted successfully");

        // -------- RETRIEVE --------
        Product product = dao.getProduct(1);
        System.out.println("\nRetrieved Product:");
        System.out.println(product);

        // -------- UPDATE --------
        dao.updateProduct(1,60000,8);

        // -------- DELETE --------
        dao.deleteProduct(2);

        // -------- SKILL 3 --------

        System.out.println("\nSort by Price ASC");
        dao.sortByPriceAsc();

        System.out.println("\nSort by Price DESC");
        dao.sortByPriceDesc();

        System.out.println("\nSort by Quantity");
        dao.sortByQuantity();

        System.out.println("\nFirst 3 Products");
        dao.firstThree();

        System.out.println("\nNext 3 Products");
        dao.nextThree();

        System.out.println("\nTotal Product Count");
        dao.countProducts();

        System.out.println("\nMin and Max Price");
        dao.minMaxPrice();

        System.out.println("\nProducts Between Price Range");
        dao.priceRange();

        System.out.println("\nNames Starting With L");
        dao.nameStart();

        System.out.println("\nNames Ending With r");
        dao.nameEnd();
    }
}

