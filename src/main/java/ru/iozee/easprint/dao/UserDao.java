package ru.iozee.easprint.dao;

import org.springframework.security.core.GrantedAuthority;
import ru.iozee.common.dao.CommonDao;
import ru.iozee.easprint.model.PrintUser;

import java.util.Set;

/**
 * @author izerenev
 *         Date: 12.05.2014
 */
public interface UserDao extends CommonDao<PrintUser> {
  void register(PrintUser user);

  PrintUser getUserByName(String name);

  Set<GrantedAuthority> getUserAuthorities(PrintUser user);
}
