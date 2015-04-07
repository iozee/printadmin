package ru.iozee.common.criteria;

import ru.iozee.common.model.CommonEntity;

import java.util.List;

public interface ICommonCriteria<Entity extends CommonEntity> {

  List<Entity> getAll();

  int getObjectsCount();

}
