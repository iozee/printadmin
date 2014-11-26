package ru.iozee.common.dao;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Repository;
import ru.iozee.common.model.Role;
import ru.iozee.common.model.User;

import java.util.HashSet;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 26.11.2014
 */
@Repository
public abstract class AbstractUserDaoImpl<UserType extends User> extends CommonDaoImpl<UserType> implements UserDao<UserType> {

  @Override
  public void register(UserType user) {
    create(user);
  }

  @Override
  public UserType getUserByName(String name) {
    return getByName(name);
  }

  @Override
  public Set<GrantedAuthority> getUserAuthorities(UserType user) {
    Set<Role> roles = user.getRoles();
    Set<GrantedAuthority> authorities = new HashSet<GrantedAuthority>(roles.size());
    for (Role role : roles) {
      authorities.add(new SimpleGrantedAuthority(role.getName()));
    }
    return authorities;
  }
}
