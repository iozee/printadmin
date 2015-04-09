package ru.iozee.common.criteria.hibernate;

import com.google.common.base.Strings;
import org.hibernate.Criteria;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Restrictions;
import ru.iozee.common.criteria.ICommonCriteria;
import ru.iozee.common.dao.MySortOrder;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.common.service.LazyViewService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
public abstract class CommonHibernateCriteria<Entity extends CommonEntity> implements ICommonCriteria<Entity> {

  private List<HibernateCriteriaTransformer> criteriaTransformers;

  private final LazyViewService<Entity> service;

  public CommonHibernateCriteria(LazyViewService<Entity> service) {
    this(service, 0, 0, null, null, null);
  }

  public CommonHibernateCriteria(LazyViewService<Entity> service, int firstItemIndex, int limit, String sortField, MySortOrder sortOrder, Map<String, Object> conditions) {
    this.service = service;
    setFirstResult(firstItemIndex);
    setMaxResult(limit);
    if (!Strings.isNullOrEmpty(sortField) && sortOrder != null) {
      addOrderByCondition(sortField, sortOrder);
    }
    if (conditions != null) {
      for (Map.Entry<String, Object> entry : conditions.entrySet()) {
        if (entry.getValue() instanceof String) {
          addStartsWithCondition(entry.getKey(), (String) entry.getValue());
        } else {
          addCondition(entry.getKey(), entry.getValue());
        }
      }
    }
  }

  private void setMaxResult(final int limit) {
    addCriteriaTransformer(new HibernateCriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        criteria.setMaxResults(limit);
      }
    });
  }

  private void setFirstResult(final int firstItemIndex) {
    addCriteriaTransformer(new HibernateCriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        criteria.setFirstResult(firstItemIndex);
      }
    });
  }

  protected void addOrderByCondition(final String sortField, final MySortOrder sortOrder) {
    addCriteriaTransformer(new HibernateCriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        criteria.addOrder(sortOrder.getHibernateOrder(sortField));
      }
    });
  }

  protected void addCriteriaTransformer(HibernateCriteriaTransformer criteriaTransformer) {
    getCriteriaTransformers().add(criteriaTransformer);
  }

  protected final void addCondition(final String attribute, final Object value) {
    addCriteriaTransformer(new HibernateCriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        criteria.add(Restrictions.eq(attribute, value));
      }
    });
  }

  protected final void addStartsWithCondition(final String attribute, final String value) {
    addCriteriaTransformer(new HibernateCriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        criteria.add(Restrictions.ilike(attribute, value, MatchMode.START));
      }
    });
  }

  protected final void addContainsCondition(final String attribute, final String value) {
    addCriteriaTransformer(new HibernateCriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        criteria.add(Restrictions.ilike(attribute, value, MatchMode.ANYWHERE));
      }
    });
  }

  protected final void addBetweenCondition(final String attribute, final Object value1, final Object value2) {
    addCriteriaTransformer(new HibernateCriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        criteria.add(Restrictions.between(attribute, value1, value2));
      }
    });
  }

  protected final void addGreaterEqualCondition(final String attribute, final Object value) {
    addCriteriaTransformer(new HibernateCriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        criteria.add(Restrictions.ge(attribute, value));
      }
    });
  }

  protected final void addLessEqualCondition(final String attribute, final Object value) {
    addCriteriaTransformer(new HibernateCriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        criteria.add(Restrictions.le(attribute, value));
      }
    });
  }

  protected final void addIsNullCondition(final String attribute) {
    addCriteriaTransformer(new HibernateCriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        criteria.add(Restrictions.isNull(attribute));
      }
    });
  }

  public final List<HibernateCriteriaTransformer> getCriteriaTransformers() {
    if (criteriaTransformers == null) {
      criteriaTransformers = new ArrayList<HibernateCriteriaTransformer>();
    }
    return criteriaTransformers;
  }

  @Override
  public final List<Entity> getAll() {
    return service.getAllByCriteria(this);
  }

  @Override
  public final int getObjectsCount() {
    return service.getObjectsCount(this);
  }
}
