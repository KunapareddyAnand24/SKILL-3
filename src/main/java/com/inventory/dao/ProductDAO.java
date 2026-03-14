package com.inventory.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class ProductDAO {

    // INSERT
    public void saveProduct(Product product) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(product);

        tx.commit();
        session.close();
    }

    // READ
    public Product getProduct(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        Product product = session.get(Product.class, id);

        session.close();
        return product;
    }

    // UPDATE
    public void updateProduct(int id, double price, int quantity) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product product = session.get(Product.class, id);

        if (product != null) {
            product.setPrice(price);
            product.setQuantity(quantity);

            session.merge(product);
            System.out.println("Product updated successfully");
        } else {
            System.out.println("Product not found");
        }

        tx.commit();
        session.close();
    }

    // DELETE
    public void deleteProduct(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Product product = session.get(Product.class, id);

        if (product != null) {
            session.remove(product);
            System.out.println("Product deleted successfully");
        } else {
            System.out.println("Product not found");
        }

        tx.commit();
        session.close();
    }

    // ---------------- SKILL 3 (HQL) ----------------

    // Sort by price ASC
    public void sortByPriceAsc() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery(
                "FROM Product p ORDER BY p.price ASC", Product.class);

        List<Product> list = q.list();

        for(Product p : list){
            System.out.println(p);
        }

        session.close();
    }

    // Sort by price DESC
    public void sortByPriceDesc() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery(
                "FROM Product p ORDER BY p.price DESC", Product.class);

        List<Product> list = q.list();

        for(Product p : list){
            System.out.println(p);
        }

        session.close();
    }

    // Sort by quantity DESC
    public void sortByQuantity() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery(
                "FROM Product p ORDER BY p.quantity DESC", Product.class);

        List<Product> list = q.list();

        for(Product p : list){
            System.out.println(p);
        }

        session.close();
    }

    // Pagination - first 3 products
    public void firstThree() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery("FROM Product", Product.class);

        q.setFirstResult(0);
        q.setMaxResults(3);

        List<Product> list = q.list();

        for(Product p : list){
            System.out.println(p);
        }

        session.close();
    }

    // Pagination - next 3 products
    public void nextThree() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery("FROM Product", Product.class);

        q.setFirstResult(3);
        q.setMaxResults(3);

        List<Product> list = q.list();

        for(Product p : list){
            System.out.println(p);
        }

        session.close();
    }

    // Count total products
    public void countProducts() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Long count = (Long) session.createQuery(
                "SELECT COUNT(p) FROM Product p").uniqueResult();

        System.out.println("Total Products = " + count);

        session.close();
    }

    // Count products where quantity > 0
    public void countAvailable() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Long count = (Long) session.createQuery(
                "SELECT COUNT(p) FROM Product p WHERE p.quantity > 0").uniqueResult();

        System.out.println("Available Products = " + count);

        session.close();
    }

    // Min and Max price
    public void minMaxPrice() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Object[] result = (Object[]) session.createQuery(
                "SELECT MIN(p.price), MAX(p.price) FROM Product p").uniqueResult();

        System.out.println("Min Price = " + result[0]);
        System.out.println("Max Price = " + result[1]);

        session.close();
    }

    // Price range filter
    public void priceRange() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery(
                "FROM Product p WHERE p.price BETWEEN 2000 AND 20000", Product.class);

        List<Product> list = q.list();

        for(Product p : list){
            System.out.println(p);
        }

        session.close();
    }

    // Name starting with L
    public void nameStart() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery(
                "FROM Product p WHERE p.name LIKE 'L%'", Product.class);

        List<Product> list = q.list();

        for(Product p : list){
            System.out.println(p);
        }

        session.close();
    }

    // Name ending with r
    public void nameEnd() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Query<Product> q = session.createQuery(
                "FROM Product p WHERE p.name LIKE '%r'", Product.class);

        List<Product> list = q.list();

        for(Product p : list){
            System.out.println(p);
        }

        session.close();
    }
}

