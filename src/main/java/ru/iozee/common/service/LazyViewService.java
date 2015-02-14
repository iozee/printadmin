package ru.iozee.common.service;

import ru.iozee.common.model.CommonEntity;
import ru.iozee.common.criteria.CommonCriteria;

import java.util.List;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
public interface LazyViewService<Entity extends CommonEntity> {

  List<Entity> getAllByCriteria(CommonCriteria criteria);

  int getObjectsCount(CommonCriteria criteria);

}
