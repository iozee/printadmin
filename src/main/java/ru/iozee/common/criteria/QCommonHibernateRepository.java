package ru.iozee.common.criteria;

import com.querydsl.core.types.dsl.EntityPathBase;
import com.querydsl.jpa.JPQLQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.model.CommonEntity;

import javax.persistence.EntityManagerFactory;
import java.util.List;

public abstract class QCommonHibernateRepository<Entity extends CommonEntity, QEntity extends EntityPathBase<Entity>> {

  @Autowired
  private EntityManagerFactory entityManagerFactory;

  private ThreadLocal<JPQLQuery<Entity>> query;

  protected abstract QEntity getEntity();

  protected final JPQLQuery<Entity> getQuery() {
    if (query == null) {
      query = new ThreadLocal<>();
    }
    if (query.get() == null) {
      query.set(new JPAQueryFactory(entityManagerFactory.createEntityManager()).selectFrom(getEntity()));
    }
    return query.get();
  }

  @Transactional(readOnly = true)
  public final List<Entity> getAll() {
    return getQuery().fetch();
  }

  @Transactional(readOnly = true)
  public final int getCount() {
    return (int) getQuery().fetchCount();
  }

}
