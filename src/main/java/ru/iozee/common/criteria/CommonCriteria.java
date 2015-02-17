package ru.iozee.common.criteria;

import org.hibernate.Criteria;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Restrictions;
import org.primefaces.model.SortOrder;
import ru.iozee.common.dao.IozeeSortOrder;
import ru.iozee.common.view.PFSortOrderConverter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
public abstract class CommonCriteria {

  private final int firstItemIndex;

  private final int limit;

  private final String sortField;

  private final IozeeSortOrder sortOrder;

  private List<CriteriaTransformer> criteriaTransformers;

  public CommonCriteria() {
    this(0, 0, "id", PFSortOrderConverter.getSortOrder(IozeeSortOrder.DESCENDING), null);
  }

  public CommonCriteria(int firstItemIndex, int limit, String sortField, SortOrder sortOrder, Map<String, Object> conditions) {
    this.firstItemIndex = firstItemIndex;
    this.limit = limit;
    this.sortField = sortField;
    this.sortOrder = PFSortOrderConverter.getSortOrder(sortOrder);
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

  protected void addCriteriaTransformer(CriteriaTransformer criteriaTransformer) {
    getCriteriaTransformers().add(criteriaTransformer);
  }

  public int getFirstItemIndex() {
    return firstItemIndex;
  }

  public int getLimit() {
    return limit;
  }

  public String getSortField() {
    return sortField;
  }

  public IozeeSortOrder getSortOrder() {
    return sortOrder;
  }

  protected final void addCondition(final String attribute, final Object value) {
    addCriteriaTransformer(new CriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        criteria.add(Restrictions.eq(attribute, value));
      }
    });
  }

  protected final void addStartsWithCondition(final String attribute, final String value) {
    addCriteriaTransformer(new CriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        criteria.add(Restrictions.ilike(attribute, value, MatchMode.START));
      }
    });
  }

  protected final void addContainsCondition(final String attribute, final String value) {
    addCriteriaTransformer(new CriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        criteria.add(Restrictions.ilike(attribute, value, MatchMode.ANYWHERE));
      }
    });
  }

  protected final void addBetweenCondition(final String attribute, final Object value1, final Object value2) {
    addCriteriaTransformer(new CriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        criteria.add(Restrictions.between(attribute, value1, value2));
      }
    });
  }

  protected final void addGreaterEqualCondition(final String attribute, final Object value) {
    addCriteriaTransformer(new CriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        criteria.add(Restrictions.ge(attribute, value));
      }
    });
  }

  protected final void addLessEqualCondition(final String attribute, final Object value) {
    addCriteriaTransformer(new CriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        criteria.add(Restrictions.le(attribute, value));
      }
    });
  }

  protected final void addIsNullCondition(final String attribute) {
    addCriteriaTransformer(new CriteriaTransformer() {
      @Override
      public void transformCriteria(Criteria criteria) {
        criteria.add(Restrictions.isNull(attribute));
      }
    });
  }

  public final List<CriteriaTransformer> getCriteriaTransformers() {
    if (criteriaTransformers == null) {
      criteriaTransformers = new ArrayList<CriteriaTransformer>();
    }
    return criteriaTransformers;
  }
}
