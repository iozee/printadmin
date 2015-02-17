package ru.iozee.common.view;

import org.primefaces.model.SortOrder;
import ru.iozee.common.dao.IozeeSortOrder;

/**
 * @author izerenev
 *         Date: 15.05.2014
 */
public class PFSortOrderConverter {

  public static IozeeSortOrder getSortOrder(SortOrder sortOrder) {
    switch (sortOrder) {
      case ASCENDING:
        return IozeeSortOrder.ASCENDING;
      case DESCENDING:
        return IozeeSortOrder.DESCENDING;
      case UNSORTED:
        return IozeeSortOrder.UNSORTED;
    }
    throw new IllegalArgumentException("Unknown sort order " + sortOrder);
  }

  public static SortOrder getSortOrder(IozeeSortOrder sortOrder) {
    switch (sortOrder) {
      case ASCENDING:
        return SortOrder.ASCENDING;
      case DESCENDING:
        return SortOrder.DESCENDING;
      case UNSORTED:
        return SortOrder.UNSORTED;
    }
    throw new IllegalArgumentException("Unknown sort order " + sortOrder);
  }
}
