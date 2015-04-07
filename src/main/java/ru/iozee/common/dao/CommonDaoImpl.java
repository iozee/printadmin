package ru.iozee.common.dao;

import com.mysema.query.jpa.JPQLQuery;
import com.mysema.query.jpa.hibernate.HibernateQuery;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import ru.iozee.common.criteria.hibernate.CommonHibernateCriteria;
import ru.iozee.common.criteria.hibernate.HibernateCriteriaTransformer;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.common.utils.CriteriaUtils;

import java.lang.reflect.ParameterizedType;
import java.util.List;

/**
 * @author izerenev
 *         Date: 04.02.14
 */
public abstract class CommonDaoImpl<Entity extends CommonEntity> implements CommonDao<Entity>, JpqlQueryConstructor {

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
    return CriteriaUtils.listAndCast(createCriteria());
  }

  public final List<Entity> getByCriteria(CommonHibernateCriteria commonHibernateCriteria) {
    Criteria criteria = createCriteria();
    for (HibernateCriteriaTransformer criteriaTransformer : commonHibernateCriteria.getCriteriaTransformers()) {
      criteriaTransformer.transformCriteria(criteria);
    }
    return CriteriaUtils.listAndCast(criteria);
  }

  public final int getCountByCriteria(CommonHibernateCriteria commonHibernateCriteria) {
    Criteria criteria = createCriteria();
    for (HibernateCriteriaTransformer criteriaTransformer : commonHibernateCriteria.getCriteriaTransformers()) {
      criteriaTransformer.transformCriteria(criteria);
    }
    criteria.setFirstResult(0);
    criteria.setMaxResults(0);
    return ((Number) criteria.setProjection(Projections.rowCount()).uniqueResult()).intValue();
  }

  @Override
  public final void update(Entity e) {
    getSession().update(e);
  }

  @SuppressWarnings("unchecked")
  @Override
  public final Entity getFirstDESC(String attribute) {
    return (Entity) createCriteria().addOrder(Order.desc(attribute)).setMaxResults(1).uniqueResult();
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

  @Override
  public final Entity getByName(String name) {
    return CriteriaUtils.getAndCast(createCriteria().add(Restrictions.eq("name", name)));
  }

  @Override
  public final void refresh(Entity entity) {
    getSession().refresh(entity);
  }

  @Override
  public final JPQLQuery getJpqlQuery() {
    return new HibernateQuery(getSession());
  }
}
