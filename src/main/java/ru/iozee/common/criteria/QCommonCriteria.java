package ru.iozee.common.criteria;

import com.mysema.query.jpa.JPQLQuery;
import ru.iozee.common.MyBeansFactory;

public abstract class QCommonCriteria {

  JPQLQuery query;

  public QCommonCriteria() {
    query = MyBeansFactory.getInstance().getJpqlQuery();
  }

}
