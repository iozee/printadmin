package ru.iozee.easprint.service;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import ru.iozee.easprint.model.PrintUser;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.Collection;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 12.05.2014
 */
public interface UserService extends UserDetailsService {
  void register(PrintUser user) throws UnsupportedEncodingException, NoSuchAlgorithmException;

  String getEncodedPassword(String password) throws NoSuchAlgorithmException, UnsupportedEncodingException;

  boolean isLoggedIn();

  Set<String> getRoles();

  Collection<? extends GrantedAuthority> getAuthorities();
}
