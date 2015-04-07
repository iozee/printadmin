package ru.iozee.common.criteria.hibernate;

import org.hibernate.Criteria;

/**
 * @author izerenev
 *         Date: 12.02.2015
 */
public interface HibernateCriteriaTransformer {

  void transformCriteria(Criteria criteria);

}
