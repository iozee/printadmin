package ru.iozee.common.criteria;

import com.mysema.query.jpa.JPQLQuery;
import com.mysema.query.types.Predicate;
import com.mysema.query.types.expr.BooleanExpression;
import com.mysema.query.types.path.EntityPathBase;
import ru.iozee.common.MyBeansFactory;
import ru.iozee.common.model.CommonEntity;

import java.util.List;

public abstract class QCommonCriteria<Entity extends CommonEntity, QEntity extends EntityPathBase<Entity>> implements ICommonCriteria<Entity> {

  private JPQLQuery query;

  private QEntity entity;

  private Predicate expression;

  public QCommonCriteria(QEntity entity) {
    query = MyBeansFactory.getInstance().getJpqlQueryFactory().getJPQLQuery();
    query = query.from(entity);
    this.entity = entity;
  }

  protected final QEntity getEntity() {
    return entity;
  }

  protected final JPQLQuery getQuery() {
    return query;
  }

  protected final void setQuery(JPQLQuery query) {
    this.query = query;
  }

  protected final void addCondition(BooleanExpression expression) {
    if (this.expression == null) {
      this.expression = expression;
    } else {
      expression.and(expression);
    }
  }

  @Override
  public final List<Entity> getAll() {
    return expression != null ? query.where(expression).list(entity) : query.list(entity);
  }

  @Override
  public final int getObjectsCount() {
    return (int) (expression != null ? query.where(expression).count() : query.count());
  }
}
