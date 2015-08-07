package ru.iozee.common.criteria.jpqlfactory;

import com.mysema.query.jpa.JPQLQuery;
import org.hibernate.Session;

public interface IJPQLQueryFactory {

  JPQLQuery getJPQLQuery(Session session);

}
