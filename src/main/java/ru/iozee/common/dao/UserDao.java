package ru.iozee.common.dao;

import org.springframework.security.core.GrantedAuthority;
import ru.iozee.common.model.User;

import java.util.Set;

/**
 * @author izerenev
 *         Date: 12.05.2014
 */
public interface UserDao<UserType extends User> extends CommonDao<UserType> {

  void register(UserType user);

  UserType getUserByName(String name);

  Set<GrantedAuthority> getUserAuthorities(UserType user);

}
