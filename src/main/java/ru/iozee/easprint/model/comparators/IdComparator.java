package ru.iozee.easprint.model.comparators;

import ru.iozee.common.model.CommonEntity;

import java.util.Comparator;

/**
 * @author izerenev
 *         Date: 17.06.2014
 */
public class IdComparator implements Comparator<CommonEntity> {
  @Override
  public int compare(CommonEntity o1, CommonEntity o2) {
    if (o1.getId() > o2.getId()) {
      return 1;
    }
    if (o1.getId() < o2.getId()) {
      return -1;
    }
    return 0;
  }
}
