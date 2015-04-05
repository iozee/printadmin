package ru.iozee.common.dao;

import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.criteria.CommonCriteria;
import ru.iozee.common.model.CommonEntity;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.criteria.CriteriaQuery;
import java.lang.reflect.ParameterizedType;
import java.util.List;

/**
 * @author izerenev
 *         Date: 04.02.14
 */
@Transactional(propagation = Propagation.REQUIRED)
public abstract class CommonDaoImpl<Entity extends CommonEntity> implements CommonDao<Entity> {

  @PersistenceContext
  private EntityManager entityManager;

  private final Class<Entity> entityClass;

  @SuppressWarnings("unchecked")
  protected CommonDaoImpl() {
    // hack to get the generic class
    entityClass = (Class<Entity>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
  }

  @Override
  public final Entity create(Entity e) {
    entityManager.persist(e);
    return e;
  }

  @Override
  public final void delete(Entity entity) {
    entityManager.remove(entity);
  }

  @Override
  public final List<Entity> getAll() {
    CriteriaQuery cq = this.entityManager.getCriteriaBuilder().createQuery();
    cq.select(cq.from(entityClass));
    return entityManager.createQuery(cq).getResultList();
  }

  public final List<Entity> getByCriteria(CommonCriteria commonCriteria) {
    return getAll();
  }

  public final int getCountByCriteria(CommonCriteria commonCriteria) {
    return 47;
  }

  @Override
  public final void update(Entity e) {
    entityManager.merge(e);
  }

  @SuppressWarnings("unchecked")
  @Override
  public final Entity getFirstDESC(String attribute) {
    return null;
  }

  @SuppressWarnings("unchecked")
  @Override
  public final Entity getById(int id) {
    return entityManager.find(entityClass, id);
  }

  @Override
  public final void refresh(Entity entity) {
  }
}
