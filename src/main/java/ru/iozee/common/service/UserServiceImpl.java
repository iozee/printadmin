package ru.iozee.common.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.dao.UserDao;
import ru.iozee.common.model.User;
import ru.iozee.common.security.Roles;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 26.02.14
 */
@Service
@Transactional
public class UserServiceImpl implements UserService<User> {

  @Qualifier("userDaoImpl")
  @Autowired
  private UserDao<User> dao;

  @Autowired
  private PasswordEncoder passwordEncoder;

  @Override
  public void register(User user) throws UnsupportedEncodingException, NoSuchAlgorithmException {
    user.setEnabled(true);
    user.setPassword(passwordEncoder.encode(user.getPassword()));
    dao.register(user);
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

  @Override
  @Transactional(readOnly = true)
  public boolean isLoggedIn() {
    for (GrantedAuthority authority : SecurityContextHolder.getContext().getAuthentication().getAuthorities()) {
      if (Roles.getAuthorizedRoles().contains(authority.getAuthority())) {
        return true;
      }
    }
    return false;
  }

  @Override
  @Transactional(readOnly = true)
  public Set<String> getRoles() {
    Set<String> roles = new HashSet<String>();
    for (GrantedAuthority authority : SecurityContextHolder.getContext().getAuthentication().getAuthorities()) {
      roles.add(authority.getAuthority());
    }
    return !roles.isEmpty() ? roles : Collections.<String>emptySet();
  }
}
