package ru.iozee.common.criteria;

import com.mysema.query.jpa.JPQLQuery;
import com.mysema.query.types.path.EntityPathBase;
import ru.iozee.common.MyBeansFactory;
import ru.iozee.common.dao.MySortOrder;
import ru.iozee.common.model.CommonEntity;

import java.util.List;
import java.util.Map;

public abstract class QCommonCriteria<Entity extends CommonEntity, QEntity extends EntityPathBase<Entity>> implements ICommonCriteria<Entity> {

  private JPQLQuery query;

  public QCommonCriteria() {
    query = MyBeansFactory.getInstance().getJpqlQueryFactory().getJPQLQuery();
    query = query.from(getEntity());
  }

  public QCommonCriteria(int firstItemIndex, int limit, String sortField, MySortOrder sortOrder, Map<String, Object> conditions) {

  }

  public abstract QEntity getEntity();

  protected final JPQLQuery getQuery() {
    return query;
  }

  protected final void setQuery(JPQLQuery query) {
    this.query = query;
  }

  @Override
  public final List<Entity> getAll() {
    return query.list(getEntity());
  }

  @Override
  public final int getObjectsCount() {
    return (int) query.count();
  }
}
