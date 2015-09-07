package ru.iozee.common.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Repository;
import ru.iozee.common.criteria.QUserRepository;
import ru.iozee.common.model.Role;
import ru.iozee.common.model.User;

import java.util.HashSet;
import java.util.Set;

@Repository
public class UserDaoImpl extends HibernateDaoImpl<User> implements UserDao {

  @Autowired
  @Lazy
  private QUserRepository userRepository;

  @Override
  public void register(User user) {
    create(user);
  }

  @Override
  public User getUserByName(String name) {
    return userRepository.getUserByName(name);
  }

  @Override
  public Set<GrantedAuthority> getUserAuthorities(User user) {
    Set<Role> roles = user.getRoles();
    Set<GrantedAuthority> authorities = new HashSet<GrantedAuthority>(roles.size());
    for (Role role : roles) {
      authorities.add(new SimpleGrantedAuthority(role.getName()));
    }
    return authorities;
  }

}
