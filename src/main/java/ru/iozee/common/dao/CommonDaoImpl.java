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
    return CriteriaUtils.listAndCast(getCriteria().setCacheable(true).addOrder(Order.asc("id")));
  }

  public final List<Entity> getAllByCriteria(MyCriteria myCriteria) {
    Criteria criteria = getCriteria().setFirstResult(myCriteria.getFirstItemIndex()).setMaxResults(myCriteria.getItemsPerPage());
    if (myCriteria.getSortOrder() != null && !Strings.isNullOrEmpty(myCriteria.getSortField()) && myCriteria.getSortOrder().getHibernateOrder(myCriteria.getSortField()) != null) {
      criteria.addOrder(myCriteria.getSortOrder().getHibernateOrder(myCriteria.getSortField()));
    } else {
      // if no order specified - order by id DESC
      criteria.addOrder(Order.desc("id"));
    }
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

  public final int getAllRowCount() {
    return ((Number) getCriteria().setProjection(Projections.rowCount()).setCacheable(true).uniqueResult()).intValue();
  }

  @Override
  public final void update(Entity e) {
    getSession().update(e);
  }

  @Override
  public final List<Entity> getAllASC(String attribute) {
    return CriteriaUtils.listAndCast(getCriteria().addOrder(Order.asc(attribute)).setCacheable(true));
  }

  @Override
  public final List<Entity> getAllDESC(String attribute) {
    return CriteriaUtils.listAndCast(getCriteria().addOrder(Order.desc(attribute)).setCacheable(true));
  }

  @Override
  public final Entity getFirstASC(String attribute) {
    return (Entity) getCriteria().addOrder(Order.asc(attribute)).setMaxResults(1).uniqueResult();
  }

  @Override
  public final Entity getFirstDESC(String attribute) {
    return (Entity) getCriteria().addOrder(Order.desc(attribute)).setMaxResults(1).uniqueResult();
  }

  protected final Session getSession() {
    return sessionFactory.getCurrentSession();
  }

  protected final Criteria getCriteria() {
    return getSession().createCriteria(entityClass);
  }

  protected final Criteria getCriteria(Class<? extends CommonEntity> clazz) {
    return getSession().createCriteria(clazz);
  }

  @Override
  public final Entity getById(int id) {
    if (id < 1) {
      throw new IllegalArgumentException("Error getting object of class " + entityClass.getName() + ". Incorrect id value: " + id + ".");
    }
    return (Entity) getSession().get(entityClass, id);
  }

  @Override
  public final Entity getByName(String name) {
    return CriteriaUtils.getAndCast(getCriteria().add(Restrictions.eq("name", name)));
  }

  @Override
  public final void refresh(Entity entity) {
    getSession().refresh(entity);
  }
}
