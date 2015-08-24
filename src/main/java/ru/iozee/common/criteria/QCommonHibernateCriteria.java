package ru.iozee.common.criteria;

import com.google.common.base.CaseFormat;
import com.mysema.query.jpa.JPQLQuery;
import com.mysema.query.types.path.EntityPathBase;
import com.mysema.query.types.path.NumberPath;
import com.mysema.query.types.path.PathBuilder;
import org.hibernate.Session;
import org.hibernate.Transaction;
import ru.iozee.common.MyBeansFactory;
import ru.iozee.common.dao.MySortOrder;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.model.Order;
import ru.iozee.easprint.querydsl.model.QClient;
import ru.iozee.easprint.querydsl.model.QOrder;

import java.util.List;
import java.util.Map;

public abstract class QCommonHibernateCriteria<Entity extends CommonEntity, QEntity extends EntityPathBase<Entity>> implements ICommonCriteria<Entity> {

  private JPQLQuery query;

  private Session session;

  private Transaction transaction;

  private boolean lazyDataModel;

  public QCommonHibernateCriteria() {
    session = MyBeansFactory.getInstance().getSessionFactory().openSession();
    query = MyBeansFactory.getInstance().getJpqlQueryFactory().getJPQLQuery(session);
    query = query.from(getEntity());
    transaction = session.beginTransaction();
  }

  public QCommonHibernateCriteria(int firstItemIndex, int limit, String sortField, MySortOrder sortOrder, Map<String, Object> conditions) {
    this();
    lazyDataModel = true;
    query.offset(firstItemIndex).limit(limit);
  }

  public void setLimit(int limit) {
    query.limit(limit);
  }

  private void processConditions(Map<String, Object> conditions) {

    String className = getEntity().getClass().getSimpleName().substring(1);
    className = CaseFormat.UPPER_CAMEL.to(CaseFormat.LOWER_CAMEL, className);
    PathBuilder pathBuilder = new PathBuilder(getEntity().getClass(), className);

    for (Map.Entry<String, Object> condition : conditions.entrySet()) {

      PathBuilder builder = pathBuilder.get(condition.getKey());
      query.where(builder.eq(condition.getValue()));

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
    List<Entity> list = query.list(getEntity());
    if (!lazyDataModel) {
      commit();
    }
    return list;
  }

  @Override
  public final int getCount() {
    int count = (int) query.count();
    commit();
    return count;
  }

  private void commit() {
    session.flush();
    transaction.commit();
    session.close();
  }
}
