package ru.iozee.common.criteria;

import ru.iozee.common.model.User;
import ru.iozee.easprint.querydsl.QUser;

public class QUserRepository extends QCommonHibernateRepository<User, QUser> {

  @Override
  protected QUser getEntity() {
    return QUser.user;
  }

  public User getUserByName(String name) {
    return getQuery().where(getEntity().name.equalsIgnoreCase(name)).fetchOne();
  }
}
