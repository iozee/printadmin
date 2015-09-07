package ru.iozee.common.criteria;

import com.querydsl.core.types.dsl.EntityPathBase;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.service.ICriteria;

import javax.annotation.PostConstruct;
import java.util.List;

public abstract class QCriteriaHibernateRepository
    <Entity extends CommonEntity,
        QEntity extends EntityPathBase<Entity>,
        Criteria extends ICriteria>
    extends QCommonHibernateRepository<Entity, QEntity> {

  @PostConstruct
  public void init2() {
    System.out.println(2);
  }

  @Transactional(readOnly = true)
  public final List<Entity> getAllByCriteria(Criteria criteria) {
    applyCriteria(criteria);
    return getAll();
  }

  @Transactional(readOnly = true)
  public final int getCountByCriteria(Criteria criteria) {
    applyCriteria(criteria);
    return getCount();
  }

  protected abstract void applyCriteria(Criteria criteria);

}
