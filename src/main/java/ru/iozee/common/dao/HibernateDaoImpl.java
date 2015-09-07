package ru.iozee.common.dao;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.common.utils.CriteriaUtils;

import java.lang.reflect.ParameterizedType;
import java.util.List;

public abstract class HibernateDaoImpl<Entity extends CommonEntity> implements CommonDao<Entity> {

  @Autowired
  private SessionFactory sessionFactory;

  private final Class<Entity> entityClass;

  @SuppressWarnings("unchecked")
  protected HibernateDaoImpl() {
    // hack to get the generic class
    entityClass = (Class<Entity>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
  }

  @Override
  public final Entity create(Entity e) {
    getSession().save(e);
    return e;
  }

  @Override
  public final void delete(Entity entity) {
    getSession().delete(entity);
  }

  @Override
  public final List<Entity> getAll() {
    return CriteriaUtils.listAndCast(createCriteria());
  }

  @Override
  public final void update(Entity e) {
    getSession().update(e);
  }

  protected Session getSession() {
    return sessionFactory.getCurrentSession();
  }

  protected final Criteria createCriteria() {
    return getSession().createCriteria(entityClass, entityClass.getSimpleName() + "Alias");
  }

  @SuppressWarnings("unchecked")
  @Override
  public final Entity getById(int id) {
    if (id < 1) {
      throw new IllegalArgumentException("Error getting object of class " + entityClass.getName() + ". Incorrect id value: " + id + ".");
    }
    return (Entity) getSession().get(entityClass, id);
  }

  public final void refresh(Entity entity) {
    getSession().refresh(entity);
  }

}
