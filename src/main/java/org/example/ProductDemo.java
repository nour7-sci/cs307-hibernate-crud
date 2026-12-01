package org.example;

import org.example.dao.CategoryDao;
import org.example.dao.ProductDao;
import org.example.model.Category;
import org.example.model.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

public class ProductDemo {

  public static void main(String[] args) {
    CategoryDao categoryDao = new CategoryDao();
    ProductDao productDao = new ProductDao();

    try (SessionFactory factory = DBConfig.SESSION_FACTORY) {
//      Category electronics = new Category("Electronics");
//      Category books = new Category("Books");
//      Category sports = new Category("Sports");
//      categoryDao.insert(electronics);
//      categoryDao.insert(books);
//      categoryDao.insert(sports);
//
//      productDao.insert(new Product("Laptop", 950.0, electronics));
//      productDao.insert(new Product("Phone", 600.0, electronics));
//      productDao.insert(new Product("Headphones", 80.0, electronics));
//      productDao.insert(new Product("Keyboard", 35.0, electronics));
//      productDao.insert(new Product("Mouse", 20.0, electronics));
//      productDao.insert(new Product("Monitor", 210.0, electronics));
//      productDao.insert(new Product("Clean Code", 40.0, books));
//      productDao.insert(new Product("Effective Java", 45.0, books));
//      productDao.insert(new Product("Design Patterns", 50.0, books));
//      productDao.insert(new Product( "Refactoring", 42.0, books));
//      productDao.insert(new Product( "SQL Basics", 25.0, books));
//      productDao.insert(new Product( "Java Persistence", 55.0, books));
//      productDao.insert(new Product( "Football", 30.0, sports));
//      productDao.insert(new Product( "Basketball", 28.0, sports));
//      productDao.insert(new Product( "Tennis Racket", 90.0, sports));
//      productDao.insert(new Product( "Running Shoes", 120.0, sports));
//      productDao.insert(new Product( "Yoga Mat", 22.0, sports));
//      productDao.insert(new Product( "Dumbbells", 60.0, sports));
//      productDao.insert(new Product( "Water Bottle", 12.0, sports));
//      productDao.insert(new Product( "Jump Rope", 8.0, sports));
//





      try (Session session = DBConfig.SESSION_FACTORY.openSession()) {

        Category c1 = session.find(Category.class, 1);
      }

      try (Session session = DBConfig.SESSION_FACTORY.openSession()) {

        Category c1 = session.find(Category.class, 1);
//        Category c2 = session.find(Category.class, 2);
        Category c3 = session.find(Category.class, 1);
//
//        Category c4 = session.find(Category.class, 1);


        List<Category> l1 =  session.createSelectionQuery("FROM Category c ORDER BY c.id", Category.class).setCacheable(true).getResultList();
        for(Category c : l1){
          System.out.println(c);
        }
        List<Category> l2 =  session.createSelectionQuery("FROM Category c ORDER BY c.id", Category.class).setCacheable(true).getResultList();
        for(Category c : l2){
          System.out.println(c);
        }

        List<Product> p1 =  productDao.findAll(2, 1000);
        for(Product p : p1){
          System.out.println(p);
        }


      }





      } catch (Exception ex) {
        System.err.println(ex.getMessage());
      }

    }




}
