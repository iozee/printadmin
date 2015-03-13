package ru.iozee;

import net.sf.ehcache.hibernate.HibernateUtil;
import org.hibernate.Filter;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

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
    //System.out.println("****** Enabled Filter ******");
    //Filter filter = session.enableFilter("stockRecordFilter");
  }

}
