package ru.iozee.common.dao;

import com.google.common.base.Strings;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import ru.iozee.common.criteria.MyCondition;
import ru.iozee.common.criteria.MyCriteria;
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

  public final List<Entity> getAll(MyCriteria myCriteria) {
    Criteria criteria = createCriteria()
        .setFirstResult(myCriteria.getFirstItemIndex()) // offset
        .setMaxResults(myCriteria.getLimit());          // limit
    //  order
    if (myCriteria.getSortOrder() != null && !Strings.isNullOrEmpty(myCriteria.getSortField()) && myCriteria.getSortOrder().getHibernateOrder(myCriteria.getSortField()) != null) {
      criteria.addOrder(myCriteria.getSortOrder().getHibernateOrder(myCriteria.getSortField()));
    } else {
      // if no order specified - order by id DESC
      criteria.addOrder(Order.desc("id"));
    }
    // conditions
    if (myCriteria.getConditions() != null && !myCriteria.getConditions().isEmpty()) {
      for (MyCondition condition : myCriteria.getConditions()) {
        condition.addToHibernateCriteria(criteria);
      }
    } else {
      // cache results if no filters are applied
      criteria.setCacheable(true);
    }
    return CriteriaUtils.listAndCast(criteria);
  }

  public final int getAllCount(MyCriteria myCriteria) {
    Criteria criteria = createCriteria();
    if (myCriteria.getConditions() != null && !myCriteria.getConditions().isEmpty()) {
      for (MyCondition condition : myCriteria.getConditions()) {
        condition.addToHibernateCriteria(criteria);
      }
    } else {
      // cache results if no filters are applied
      criteria.setCacheable(true);
    }
    return ((Number) criteria.setProjection(Projections.rowCount()).uniqueResult()).intValue();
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
    return getSession().createCriteria(entityClass);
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
