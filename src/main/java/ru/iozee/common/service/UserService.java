package ru.iozee.common.service;

import org.springframework.security.core.userdetails.UserDetailsService;
import ru.iozee.common.model.User;

import java.util.Set;

/**
 * @author izerenev
 *         Date: 12.05.2014
 */
public interface UserService extends UserDetailsService {

  User getCurrentUser();

  void register(User user);

  boolean isLoggedIn();

  Set<String> getRoles();

  boolean hasAnyRole(String... roles);

  boolean hasAllRoles(String... roles);

}
