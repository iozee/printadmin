package ru.iozee.printadmin.dao;

import ru.iozee.printadmin.model.CommonEntity;
import ru.iozee.printadmin.service.ICriteria;

import java.util.List;

public interface CriteriaDao<Entity extends CommonEntity, Criteria extends ICriteria> {

    List<Entity> getAllByCriteria(Criteria criteria);

    int getCountByCriteria(Criteria criteria);

}
