package ru.iozee.common.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.dao.UserDao;
import ru.iozee.common.model.User;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;

/**
 * @author izerenev
 *         Date: 26.02.14
 */
@Service
@Transactional
public class UserServiceImpl extends AbstractUserServiceImpl<User> {

  @Qualifier("userDaoImpl")
  @Autowired
  private UserDao<User> dao;

  @Override
  public void register(User user) throws UnsupportedEncodingException, NoSuchAlgorithmException {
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
