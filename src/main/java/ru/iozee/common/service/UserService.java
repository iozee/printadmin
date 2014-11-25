package ru.iozee.common.service;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import ru.iozee.common.model.User;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 12.05.2014
 */
public interface UserService<UserType extends User> extends UserDetailsService {

  void register(UserType user) throws UnsupportedEncodingException, NoSuchAlgorithmException;

  String getEncodedPassword(String password) throws NoSuchAlgorithmException, UnsupportedEncodingException;

  boolean isLoggedIn();

  Set<String> getRoles();

  Collection<? extends GrantedAuthority> getAuthorities();

}
