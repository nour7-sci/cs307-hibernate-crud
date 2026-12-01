package org.example.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.example.DBConfig;
import org.example.model.Category;
import org.example.model.Product;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class ProductDao {

  // BEFORE pagination: loads every row in the table

  public List<Product> findAll() {
    try (Session session = DBConfig.SESSION_FACTORY.openSession()) {
      return session.createSelectionQuery("FROM Product p ORDER BY p.id", Product.class)
              .getResultList();
    } catch (Exception ex) {
      System.err.println(ex.getMessage());
    }
    return new ArrayList<>();
  }
  public List<Product> findAll(int pageNo, int pageSize) {
    try (Session session = DBConfig.SESSION_FACTORY.openSession()) {
      return session.createSelectionQuery("FROM Product p ORDER BY p.id", Product.class)
              .setFirstResult((pageNo-1)*pageSize).setMaxResults(pageSize)
          .getResultList();
    } catch (Exception ex) {
      System.err.println(ex.getMessage());
    }
    return new ArrayList<>();
  }

  // BEFORE caching: every call opens a new session, so every call runs a SELECT
  public Optional<Product> findById(int id) {
    try (Session session = DBConfig.SESSION_FACTORY.openSession()) {
      return Optional.ofNullable(session.find(Product.class, id));
    } catch (Exception ex) {
      System.err.println(ex.getMessage());
    }
    return Optional.empty();
  }

  // BEFORE sequences: the caller must set product.id by hand
  public boolean insert(Product product) {
    Transaction transaction = null;
    try (Session session = DBConfig.SESSION_FACTORY.openSession()) {
      transaction = session.beginTransaction();
      session.persist(product);
      transaction.commit();
      return true;
    } catch (Exception ex) {
      if (transaction != null) {
        transaction.rollback();
      }
      System.err.println(ex.getMessage());
    }
    return false;
  }

  public boolean update(int id, String name, double price, int categoryId) {
    Transaction transaction = null;
    try (Session session = DBConfig.SESSION_FACTORY.openSession()) {
      transaction = session.beginTransaction();
      Product product = session.find(Product.class, id);
      boolean found = product != null;
      if (found) {
        product.setName(name);
        product.setPrice(price);
        product.setCategory(session.getReference(Category.class, categoryId));
      }
      transaction.commit();
      return found;
    } catch (Exception ex) {
      if (transaction != null) {
        transaction.rollback();
      }
      System.err.println(ex.getMessage());
    }
    return false;
  }

  public boolean delete(int id) {
    Transaction transaction = null;
    try (Session session = DBConfig.SESSION_FACTORY.openSession()) {
      transaction = session.beginTransaction();
      Product product = session.find(Product.class, id);
      boolean found = product != null;
      if (found) {
        session.remove(product);
      }
      transaction.commit();
      return found;
    } catch (Exception ex) {
      if (transaction != null) {
        transaction.rollback();
      }
      System.err.println(ex.getMessage());
    }
    return false;
  }
}
