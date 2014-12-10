package ru.iozee.common.service;

import ru.iozee.common.model.CommonEntity;
import ru.iozee.common.criteria.MyCriteria;

import java.util.List;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
public interface LazyViewService<Entity extends CommonEntity> {

  List<Entity> getAllByCriteria(MyCriteria criteria);

  int getObjectsCount(MyCriteria criteria);

}
