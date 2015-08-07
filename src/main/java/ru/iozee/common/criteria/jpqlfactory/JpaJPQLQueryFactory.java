package ru.iozee.common.criteria.jpqlfactory;

import com.mysema.query.jpa.JPQLQuery;
import org.hibernate.Session;


public class JpaJPQLQueryFactory implements IJPQLQueryFactory {

  @Override
  public JPQLQuery getJPQLQuery(Session session) {
    throw new UnsupportedOperationException();
  }

}
