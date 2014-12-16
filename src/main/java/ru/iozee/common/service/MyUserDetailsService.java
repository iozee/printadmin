package ru.iozee.common.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.dao.UserDao;
import ru.iozee.common.model.User;

import java.io.Serializable;

/**
 * @author izerenev
 *         Date: 26.02.14
 */
@Service
@Transactional
public class MyUserDetailsService implements UserDetailsService, Serializable {

  @Autowired
  private UserDao dao;

  @Autowired
  private PasswordEncoder passwordEncoder;

  @Transactional(readOnly = true)
  protected final void setUserPassword(User user) {
    user.setEnabled(true);
    user.setPassword(passwordEncoder.encode(user.getPassword()));
  }

  @Override
  @Transactional(readOnly = true)
  public UserDetails loadUserByUsername(String name) throws UsernameNotFoundException {
    User user = dao.getUserByName(name);
    if (user != null) {
      return new UserData(user, true, true, true, dao.getUserAuthorities(user));
    }
    return null;
  }
}
