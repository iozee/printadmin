package ru.iozee.common.criteria;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import java.util.Arrays;
import java.util.List;

/**
 * @author izerenev
 *         Date: 24.11.2014
 */
public class MyCondition {

  private SQLOperator sqlOperator;

  private String attribute;

  private List<Object> values;

  public MyCondition(String attribute, SQLOperator sqlOperator, Object... values) {
    this.sqlOperator = sqlOperator;
    this.attribute = attribute;
    this.values = Arrays.asList(values);
  }

  public Criteria addToHibernateCriteria(Criteria criteria) {
    switch (sqlOperator) {
      case EQUAL:
        return criteria.add(Restrictions.eq(attribute, values.get(0)));
      case BETWEEN:
        return criteria.add(Restrictions.between(attribute, values.get(0), values.get(1)));
      case GREATER_EQUAL:
        return criteria.add(Restrictions.ge(attribute, values.get(0)));
      case LESS_EQUAL:
        return criteria.add(Restrictions.le(attribute, values.get(0)));
    }
    throw new UnsupportedOperationException();
  }
}
