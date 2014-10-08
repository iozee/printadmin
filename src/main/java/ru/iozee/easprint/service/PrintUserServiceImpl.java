package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.SystemConsts;
import ru.iozee.easprint.dao.UserDao;
import ru.iozee.easprint.model.PrintUser;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 26.02.14
 */
@Service
@Transactional(propagation = Propagation.MANDATORY)
public class PrintUserServiceImpl implements UserService {

  @Autowired
  private UserDao dao;

  @Autowired
  private PasswordEncoder passwordEncoder;

  public PasswordEncoder getPasswordEncoder() {
    return passwordEncoder;
  }

  public void setPasswordEncoder(PasswordEncoder passwordEncoder) {
    this.passwordEncoder = passwordEncoder;
  }

  public UserDao getDao() {
    return dao;
  }

  public void setDao(UserDao dao) {
    this.dao = dao;
  }

  @Override
  public void register(PrintUser user) throws UnsupportedEncodingException, NoSuchAlgorithmException {
    user.setEnabled(true);
    user.setPassword(getEncodedPassword(user.getPassword()));
    dao.register(user);
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public String getEncodedPassword(String password) throws NoSuchAlgorithmException, UnsupportedEncodingException {
    return passwordEncoder.encode(password);
  }

  @Override
  public UserDetails loadUserByUsername(String name) throws UsernameNotFoundException {
    PrintUser user = dao.getUserByName(name);
    if (user != null) {
      return new PrintUserData(user, true, true, true, dao.getUserAuthorities(user));
    }
    return null;
  }

  @Override
  public boolean isLoggedIn() {
    GrantedAuthority userAuthority = new SimpleGrantedAuthority(SystemConsts.Roles.ROLE_USER);
    return getAuthorities().contains(userAuthority);
  }

  @Override
  public Set<String> getRoles() {
    Set<String> roles = new HashSet<String>();
    for (GrantedAuthority authority : getAuthorities()) {
      roles.add(authority.getAuthority());
    }
    return !roles.isEmpty() ? roles : Collections.<String>emptySet();
  }

  @Override
  public Collection<? extends GrantedAuthority> getAuthorities() {
    return SecurityContextHolder.getContext().getAuthentication().getAuthorities();
  }
}
