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

  private final SQLOperator sqlOperator;

  private final String attribute;

  private final List<Object> values;

  public MyCondition(String attribute, SQLOperator sqlOperator, Object... values) {
    this.sqlOperator = sqlOperator;
    this.attribute = attribute;
    this.values = Arrays.asList(values);
  }

  public void addToHibernateCriteria(Criteria criteria) {
    switch (sqlOperator) {
      case EQUAL:
        criteria.add(Restrictions.eq(attribute, values.get(0)));
        return;
      case BETWEEN:
        criteria.add(Restrictions.between(attribute, values.get(0), values.get(1)));
        return;
      case GREATER_EQUAL:
        criteria.add(Restrictions.ge(attribute, values.get(0)));
        return;
      case LESS_EQUAL:
        criteria.add(Restrictions.le(attribute, values.get(0)));
        return;
      case IS_NULL:
        criteria.add(Restrictions.isNull(attribute));
        return;
    }
    throw new UnsupportedOperationException();
  }
}
