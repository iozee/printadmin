package ru.iozee.common.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.common.model.User;

public interface UserDao extends CrudRepository<User, Integer>, UserDaoSpec {

  User findByName(String name);

}
