package ru.iozee.common.dao;

import ru.iozee.common.model.CommonEntity;

import java.util.List;

/**
 * @author izerenev
 *         Date: 30.01.14
 */
public interface CommonDao<Entity extends CommonEntity> {
  Entity create(Entity o);

  Entity getById(int id);

  List<Entity> getAll();

  void update(Entity o);

  void delete(Entity entity);

  List<Entity> getAllASC(String attribute);

  List<Entity> getAllDESC(String attribute);

  Entity getFirstASC(String attribute);

  Entity getFirstDESC(String attribute);

  Entity getByName(String name);

  void refresh(Entity entity);
}
