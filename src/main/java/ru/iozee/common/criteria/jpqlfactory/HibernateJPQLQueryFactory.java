package ru.iozee.common.criteria.jpqlfactory;

import com.querydsl.jpa.JPQLQueryFactory;
import com.querydsl.jpa.hibernate.HibernateQueryFactory;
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
    return new HibernateQueryFactory(currentSession);
  }

}