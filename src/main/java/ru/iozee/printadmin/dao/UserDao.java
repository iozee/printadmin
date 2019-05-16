package ru.iozee.printadmin.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.printadmin.model.User;

public interface UserDao extends CrudRepository<User, Integer>, UserDaoSpec {

    User findByName(String name);

}
