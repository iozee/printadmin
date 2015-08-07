package ru.iozee.common.criteria.jpqlfactory;

import com.mysema.query.jpa.JPQLQuery;
import com.mysema.query.jpa.hibernate.HibernateQuery;
import org.hibernate.Session;

public class HibernateJPQLQueryFactory implements IJPQLQueryFactory {

  @Override
  public JPQLQuery getJPQLQuery(Session session) {
    return new HibernateQuery(session);
  }

}
