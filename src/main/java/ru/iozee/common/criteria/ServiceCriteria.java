package ru.iozee.common.criteria;

import org.primefaces.model.SortOrder;

import java.util.Map;

/**
 * @author izerenev
 *         Date: 12.02.2015
 */
public final class ServiceCriteria extends CommonCriteria {

  public ServiceCriteria(int firstItemIndex, int limit, String sortField, SortOrder sortOrder, Map<String, Object> conditions) {
    super(firstItemIndex, limit, sortField, sortOrder, conditions);
  }

  public void addParentIsNullCondition() {
    addIsNullCondition("parent");
  }
}
