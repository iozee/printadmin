package ru.iozee.easprint.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.User;

public interface UserDao extends CrudRepository<User, Integer>, UserDaoSpec {

    User findByName(String name);

}
