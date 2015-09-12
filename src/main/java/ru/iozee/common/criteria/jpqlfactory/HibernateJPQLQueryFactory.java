package ru.iozee.common.criteria.jpqlfactory;

import com.mysema.query.jpa.JPQLQueryFactory;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;

public class HibernateJPQLQueryFactory implements IJPQLQueryFactory {

  @Autowired
  @Lazy
  private SessionFactory sessionFactory;

  @Override
  public JPQLQueryFactory getJPQLQueryFactory() {
    Session currentSession = sessionFactory.getCurrentSession();
    return null;
  }

}