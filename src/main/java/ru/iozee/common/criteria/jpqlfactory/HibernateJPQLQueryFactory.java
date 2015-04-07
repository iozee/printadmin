package ru.iozee.common.criteria.jpqlfactory;

import com.mysema.query.jpa.JPQLQuery;
import com.mysema.query.jpa.hibernate.HibernateQuery;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;


public class HibernateJPQLQueryFactory implements IJPQLQueryFactory {

  @Autowired
  private SessionFactory sessionFactory;

  @Override
  public JPQLQuery getJPQLQuery() {
    return new HibernateQuery(sessionFactory.getCurrentSession());
  }

}
