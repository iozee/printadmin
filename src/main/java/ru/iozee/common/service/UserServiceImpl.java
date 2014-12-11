package ru.iozee.common.service;

import com.google.common.collect.Sets;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.IozeeApplication;
import ru.iozee.common.dao.UserDao;
import ru.iozee.common.model.User;
import ru.iozee.common.security.Roles;

import javax.servlet.http.HttpSession;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 26.02.14
 */
@Service
@Transactional
public class UserServiceImpl implements UserService, Serializable {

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
  public final boolean isLoggedIn() {
    for (GrantedAuthority authority : getAuthoritiesFromSession()) {
      if (Roles.getAuthorizedRoles().contains(authority.getAuthority())) {
        return true;
      }
    }
    return false;
  }

  @Override
  @Transactional(readOnly = true)
  public final Set<String> getRoles() {
    Set<String> roles = new HashSet<String>();
    for (GrantedAuthority authority : getAuthoritiesFromSession()) {
      roles.add(authority.getAuthority());
    }
    return !roles.isEmpty() ? roles : Collections.<String>emptySet();
  }

  @Override
  @Transactional(readOnly = true)
  public boolean hasAllRoles(String... roles) {
    Set<String> existingRolesSet = getRoles();
    Set<String> rolesToFind = Sets.newHashSet(roles);
    return existingRolesSet.containsAll(rolesToFind);
  }

  @Override
  @Transactional(readOnly = true)
  public boolean hasAnyRole(String... roles) {
    Set<String> existingRolesSet = getRoles();
    Set<String> rolesToFind = Sets.newHashSet(roles);
    if (existingRolesSet.size() <= rolesToFind.size()) {
      return isSetsIntersect(existingRolesSet, rolesToFind);
    } else {
      return isSetsIntersect(rolesToFind, existingRolesSet);
    }
  }

  @Transactional(readOnly = true)
  private boolean isSetsIntersect(Set<String> smallerSet, Set<String> largerSet) {
    for (String value : smallerSet) {
      if (largerSet.contains(value)) {
        return true;
      }
    }
    return false;
  }

  @Transactional(readOnly = true)
  private Collection<? extends GrantedAuthority> getAuthoritiesFromSession() {
    HttpSession session = IozeeApplication.getSession();
    if (session != null && session.getAttribute("SPRING_SECURITY_CONTEXT") != null) {
      SecurityContext securityContext = (SecurityContext) session.getAttribute("SPRING_SECURITY_CONTEXT");
      if (securityContext != null) {
        Authentication authentication = securityContext.getAuthentication();
        if (authentication != null) {
          return authentication.getAuthorities();
        }
      }
    }
    return Collections.emptyList();
  }

  @Override
  @Transactional(readOnly = true)
  public User getCurrentUser() {
    return ((UserData) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUser();
  }

  @Override
  public void register(User user) {
    setUserPassword(user);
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
}
