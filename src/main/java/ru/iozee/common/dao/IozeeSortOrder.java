package ru.iozee.common.dao;

import org.hibernate.criterion.Order;

/**
 * @author izerenev
 *         Date: 15.05.2014
 */
public enum IozeeSortOrder {

  ASCENDING, DESCENDING, UNSORTED;

  public Order getHibernateOrder(String attribute) {
    switch (this) {
      case ASCENDING:
        return Order.asc(attribute);
      case DESCENDING:
        return Order.desc(attribute);
    }
    return null;
  }
}
