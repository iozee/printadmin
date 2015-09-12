package ru.iozee.common.criteria;

import com.mysema.query.types.path.EntityPathBase;
import com.mysema.query.jpa.JPQLQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.criteria.jpqlfactory.IJPQLQueryFactory;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.service.ICriteria;

import javax.annotation.PostConstruct;
import java.util.List;

public abstract class QCommonHibernateRepository<Entity extends CommonEntity, QEntity extends EntityPathBase<Entity>, Criteria extends ICriteria> {

  @Autowired
  private IJPQLQueryFactory queryFactory;

  private JPQLQuery query;

  @PostConstruct
  public void init() {
    query = queryFactory.getJPQLQueryFactory().from(getEntity());
  }

  protected abstract QEntity getEntity();

  protected final JPQLQuery getQuery() {
    return query;
  }

  @Transactional(readOnly = true)
  public final List<Entity> getAllByCriteria(Criteria criteria) {
    return applyCriteria(criteria).list(getEntity());
  }

  @Transactional(readOnly = true)
  public final int getCountByCriteria(Criteria criteria) {
    return (int) applyCriteria(criteria).count();
  }

  protected abstract JPQLQuery applyCriteria(Criteria criteria);
}
