package ru.iozee.common.view;

import org.primefaces.model.SortOrder;
import ru.iozee.common.dao.MySortOrder;

/**
 * @author izerenev
 *         Date: 15.05.2014
 */
public class PFSortOrderConverter {

  public static MySortOrder getMySortOrder(SortOrder sortOrder) {
    switch (sortOrder) {
      case ASCENDING:
        return MySortOrder.ASCENDING;
      case DESCENDING:
        return MySortOrder.DESCENDING;
      case UNSORTED:
        return MySortOrder.UNSORTED;
    }
    throw new IllegalArgumentException("Unknown sort order " + sortOrder);
  }

}
