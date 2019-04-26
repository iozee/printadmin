package ru.iozee.common.dao;

import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.service.ICriteria;

import java.util.List;

public interface CriteriaDao<Entity extends CommonEntity, Criteria extends ICriteria> {

    List<Entity> getAllByCriteria(Criteria criteria);

    int getCountByCriteria(Criteria criteria);

}
