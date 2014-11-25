package ru.iozee.common.utils;

import org.hibernate.Criteria;

import java.util.Collections;
import java.util.List;

/**
 * @author izerenev
 *         Date: 28.05.2014
 */
public class CriteriaUtils {
  public static <T> T getAndCast(Criteria criteria) {
    @SuppressWarnings("unchecked")
    Object result = criteria.uniqueResult();
    return result == null ? null : (T) result;
  }

  public static <T> List<T> listAndCast(Criteria criteria) {
    @SuppressWarnings("unchecked")
    List list = criteria.list();
    return list == null || list.isEmpty() ? Collections.emptyList() : list;
  }
}
