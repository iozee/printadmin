package ru.iozee;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;
import ru.iozee.easprint.model.Order;

public class Test {

  private static class HibernateUtils {

    private static final SessionFactory sessionFactory = buildSessionFactory();
    private static ServiceRegistry serviceRegistry;

    private static SessionFactory buildSessionFactory() {
      Configuration configuration = new Configuration();
      configuration.configure();
      serviceRegistry = new StandardServiceRegistryBuilder().applySettings(configuration.getProperties()).build();
      return configuration.buildSessionFactory(serviceRegistry);
    }

    private static SessionFactory getSessionFactory() {
      return sessionFactory;
    }
  }

  public static void main(String[] args) {
    Session session = HibernateUtils.getSessionFactory().openSession();
    session.enableFilter("deletedOrderItemFilter");
    session.createCriteria(Order.class).list();
  }

}
