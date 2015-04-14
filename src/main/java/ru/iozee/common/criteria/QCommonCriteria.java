package ru.iozee.common.criteria;

import com.mysema.query.jpa.JPQLQuery;
import com.mysema.query.types.path.EntityPathBase;
import com.mysema.query.types.path.NumberPath;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.iozee.common.MyBeansFactory;
import ru.iozee.common.dao.MySortOrder;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.querydsl.model.QClient;
import ru.iozee.easprint.querydsl.model.QOrder;

import java.util.List;
import java.util.Map;

public abstract class QCommonCriteria<Entity extends CommonEntity, QEntity extends EntityPathBase<Entity>> implements ICommonCriteria<Entity> {

  private JPQLQuery query;

  private static Logger log = LoggerFactory.getLogger(QCommonCriteria.class);

  public QCommonCriteria() {
    query = MyBeansFactory.getInstance().getJpqlQueryFactory().getJPQLQuery();
    query = query.from(getEntity());
  }

  public QCommonCriteria(int firstItemIndex, int limit, String sortField, MySortOrder sortOrder, Map<String, Object> conditions) {
    посмотреть в matadata
    this();
    query.offset(firstItemIndex).limit(limit);
    for (Map.Entry<String, Object> condition : conditions.entrySet()) {
      Object value = condition.getValue();
      if (value instanceof Number) {
        NumberPath numberPath = new NumberPath(value.getClass(), condition.getKey());
        query.where(numberPath.eq(value));
      } else if (value instanceof CommonEntity) {
        EntityPathBase path = null;
        if (value instanceof Order) {
          path = QOrder.order;
        } else if (value instanceof Client) {
          path = QClient.client;
        }
        if (path == null) {
          throw new IllegalArgumentException("Failed to process condition by object of class " + value.getClass().getCanonicalName());
        }
        query.where(path.eq(value));
      }
    }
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
