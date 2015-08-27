package ru.iozee.common.criteria;

import com.querydsl.core.types.dsl.EntityPathBase;
import com.querydsl.jpa.JPQLQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.criteria.jpqlfactory.IJPQLQueryFactory;
import ru.iozee.common.model.CommonEntity;

import javax.annotation.PostConstruct;
import java.util.List;

@Scope(value = "prototype")
public abstract class QCommonHibernateCriteria<Entity extends CommonEntity, QEntity extends EntityPathBase<Entity>> {

  @Autowired
  private IJPQLQueryFactory queryFactory;

  private JPQLQuery<Entity> query;

  @PostConstruct
  public void init() {
    query = queryFactory.getJPQLQueryFactory().selectFrom(getEntity());
  }

  public void setLimit(int limit) {
    query.limit(limit);
  }

  protected abstract QEntity getEntity();

  protected final JPQLQuery<Entity> getQuery() {
    return query;
  }

  @Transactional(readOnly = true)
  public final List<Entity> getAll() {
    return query.fetch();
  }

  @Transactional(readOnly = true)
  public final int getCount() {
    return (int) query.fetchCount();
  }

}
