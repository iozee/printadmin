package ru.iozee.common.criteria;

import org.primefaces.model.SortOrder;
import ru.iozee.common.dao.IozeeSortOrder;
import ru.iozee.common.view.PFSortOrderConverter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
public class MyCriteria {

  private final int firstItemIndex;

  private final int itemsPerPage;

  private final String sortField;

  private final IozeeSortOrder sortOrder;

  private final List<MyCondition> conditions;

  public MyCriteria(int firstItemIndex, int itemsPerPage, String sortField, SortOrder sortOrder, Map<String, Object> conditions) {
    this.firstItemIndex = firstItemIndex;
    this.itemsPerPage = itemsPerPage;
    this.sortField = sortField;
    this.sortOrder = PFSortOrderConverter.getSortOrder(sortOrder);
    this.conditions = new ArrayList<MyCondition>(conditions.size());
    for (Map.Entry<String, Object> entry : conditions.entrySet()) {
      this.conditions.add(new MyCondition(entry.getKey(), SQLOperator.EQUAL, entry.getValue()));
    }
  }

  public int getFirstItemIndex() {
    return firstItemIndex;
  }

  public int getItemsPerPage() {
    return itemsPerPage;
  }

  public String getSortField() {
    return sortField;
  }

  public IozeeSortOrder getSortOrder() {
    return sortOrder;
  }

  public List<MyCondition> getConditions() {
    return conditions;
  }

  public MyCriteria addCondition(String attribute, Object value) {
    conditions.add(new MyCondition(attribute, SQLOperator.EQUAL, value));
    return this;
  }

  public MyCriteria addCondition(String attribute, SQLOperator sqlOperator, Object... values) {
    conditions.add(new MyCondition(attribute, sqlOperator, values));
    return this;
  }

  public MyCriteria addCondition(String attribute, SQLOperator sqlOperator) {
    conditions.add(new MyCondition(attribute, sqlOperator));
    return this;
  }
}
