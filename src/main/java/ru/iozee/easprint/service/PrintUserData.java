package ru.iozee.easprint.service;

import org.springframework.security.core.GrantedAuthority;
import ru.iozee.common.service.UserData;
import ru.iozee.easprint.model.PrintUser;

import java.util.Collection;

/**
 * @author izerenev
 *         Date: 04.09.2014
 */
public class PrintUserData extends UserData {

  public PrintUserData(PrintUser user, boolean accountNonExpired, boolean credentialsNonExpired, boolean accountNonLocked, Collection<? extends GrantedAuthority> authorities) {
    super(user, accountNonExpired, credentialsNonExpired, accountNonLocked, authorities);
  }

  @Override
  public PrintUser getUser() {
    return (PrintUser) super.getUser();
  }
}
