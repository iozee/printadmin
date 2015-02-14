package ru.iozee.common.dao;

import com.google.common.base.Strings;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import ru.iozee.common.criteria.CriteriaTransformer;
import ru.iozee.common.criteria.CommonCriteria;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.common.utils.CriteriaUtils;

import java.lang.reflect.ParameterizedType;
import java.util.List;

/**
 * @author izerenev
 *         Date: 04.02.14
 */
public abstract class CommonDaoImpl<Entity extends CommonEntity> implements CommonDao<Entity> {

  @Autowired
  private SessionFactory sessionFactory;

  private final Class<Entity> entityClass;

  @SuppressWarnings("unchecked")
  protected CommonDaoImpl() {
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
    return CriteriaUtils.listAndCast(createCriteria().setCacheable(true).addOrder(Order.asc("id")));
  }

  public final List<Entity> getByCriteria(CommonCriteria commonCriteria) {
    Criteria criteria = createCriteria()
        .setFirstResult(commonCriteria.getFirstItemIndex()) // offset
        .setMaxResults(commonCriteria.getLimit());          // limit
    applySorting(commonCriteria, criteria);
    for (CriteriaTransformer criteriaTransformer : commonCriteria.getCriteriaTransformers()) {
      criteriaTransformer.transformCriteria(criteria);
    }
    return CriteriaUtils.listAndCast(criteria);
  }

  public final int getCountByCriteria(CommonCriteria commonCriteria) {
    Criteria criteria = createCriteria();
    for (CriteriaTransformer criteriaTransformer : commonCriteria.getCriteriaTransformers()) {
      criteriaTransformer.transformCriteria(criteria);
    }
    return ((Number) criteria.setProjection(Projections.rowCount()).uniqueResult()).intValue();
  }

  private void applySorting(CommonCriteria commonCriteria, Criteria criteria) {
    //  order
    if (commonCriteria.getSortOrder() != null && !Strings.isNullOrEmpty(commonCriteria.getSortField()) && commonCriteria.getSortOrder().getHibernateOrder(commonCriteria.getSortField()) != null) {
      criteria.addOrder(commonCriteria.getSortOrder().getHibernateOrder(commonCriteria.getSortField()));
    } else {
      // if no order specified - order by id DESC
      criteria.addOrder(Order.desc("id"));
    }
  }

  @Override
  public final void update(Entity e) {
    getSession().update(e);
  }

  @Override
  public final List<Entity> getAllASC(String attribute) {
    return CriteriaUtils.listAndCast(createCriteria().addOrder(Order.asc(attribute)).setCacheable(true));
  }

  @Override
  public final List<Entity> getAllDESC(String attribute) {
    return CriteriaUtils.listAndCast(createCriteria().addOrder(Order.desc(attribute)).setCacheable(true));
  }

  @SuppressWarnings("unchecked")
  @Override
  public final Entity getFirstASC(String attribute) {
    return (Entity) createCriteria().addOrder(Order.asc(attribute)).setMaxResults(1).uniqueResult();
  }

  @SuppressWarnings("unchecked")
  @Override
  public final Entity getFirstDESC(String attribute) {
    return (Entity) createCriteria().addOrder(Order.desc(attribute)).setMaxResults(1).uniqueResult();
  }

  private Session getSession() {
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

  @Override
  public final Entity getByName(String name) {
    return CriteriaUtils.getAndCast(createCriteria().add(Restrictions.eq("name", name)));
  }

  @Override
  public final void refresh(Entity entity) {
    getSession().refresh(entity);
  }
}
