package ru.iozee.common.dao;

import org.springframework.security.core.GrantedAuthority;
import ru.iozee.common.model.User;

import java.util.Set;

/**
 * @author izerenev
 *         Date: 12.05.2014
 */
public interface UserDao extends CommonDao<User> {

  void register(User user);

  User getUserByName(String name);

  Set<GrantedAuthority> getUserAuthorities(User user);

}
