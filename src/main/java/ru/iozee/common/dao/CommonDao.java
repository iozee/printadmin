package ru.iozee.common.dao;

import ru.iozee.common.model.CommonEntity;

import java.util.List;

public interface CommonDao<Entity extends CommonEntity> {

  Entity create(Entity o);

  Entity getById(int id);

  List<Entity> getAll();

  void update(Entity o);

  void delete(Entity entity);

}
