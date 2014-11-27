package ru.iozee.common.service;

import org.springframework.security.core.userdetails.UserDetailsService;
import ru.iozee.common.model.User;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 12.05.2014
 */
public interface UserService<UserType extends User> extends UserDetailsService {

  UserType getCurrentUser();

  void register(UserType user) throws UnsupportedEncodingException, NoSuchAlgorithmException;

  boolean isLoggedIn();

  Set<String> getRoles();

  boolean hasAnyRole(String... roles);

  boolean hasAllRoles(String... roles);

}
