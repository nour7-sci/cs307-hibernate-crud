package org.example.dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.example.DBConfig;
import org.example.model.Category;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class CategoryDao {

  public List<Category> findAll() {
    try (Session session = DBConfig.SESSION_FACTORY.openSession()) {
      return session.createSelectionQuery("FROM Category c ORDER BY c.id", Category.class)
          .getResultList();
    } catch (Exception ex) {
      System.err.println(ex.getMessage());
    }
    return new ArrayList<>();
  }

  public Optional<Category> findById(int id) {
    try (Session session = DBConfig.SESSION_FACTORY.openSession()) {
      return Optional.ofNullable(session.find(Category.class, id));
    } catch (Exception ex) {
      System.err.println(ex.getMessage());
    }
    return Optional.empty();
  }

  // BEFORE sequences: the caller must set category.id by hand
  public boolean insert(Category category) {
    Transaction transaction = null;
    try (Session session = DBConfig.SESSION_FACTORY.openSession()) {
      transaction = session.beginTransaction();
      session.persist(category);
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
}
