package ru.iozee.common.criteria;

import org.hibernate.Criteria;

/**
 * @author izerenev
 *         Date: 12.02.2015
 */
public interface CriteriaTransformer {

  void transformCriteria(Criteria criteria);

}
