package ru.iozee.easprint.dao;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.CommonDaoImpl;
import ru.iozee.common.model.Role;
import ru.iozee.easprint.model.PrintUser;

import java.util.HashSet;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 26.02.14
 */
@Repository
public class PrintUserDaoImpl extends CommonDaoImpl<PrintUser> implements UserDao {
  @Override
  public void register(PrintUser user) {
    create(user);
  }

  @Override
  public PrintUser getUserByName(String name) {
    return getByName(name);
  }

  @Override
  public Set<GrantedAuthority> getUserAuthorities(PrintUser user) {
    Set<Role> roles = user.getRoles();
    Set<GrantedAuthority> authorities = new HashSet<GrantedAuthority>(roles.size());
    for (Role role : roles) {
      authorities.add(new SimpleGrantedAuthority(role.getName()));
    }
    return authorities;
  }
}
