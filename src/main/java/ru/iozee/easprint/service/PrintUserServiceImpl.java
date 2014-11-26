package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.dao.UserDao;
import ru.iozee.common.service.AbstractUserServiceImpl;
import ru.iozee.easprint.model.PrintUser;

import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;

/**
 * @author izerenev
 *         Date: 26.02.14
 */
@Service
@Transactional
public class PrintUserServiceImpl extends AbstractUserServiceImpl<PrintUser> {

  @Qualifier("printUserDaoImpl")
  @Autowired
  private UserDao<PrintUser> dao;

  @Override
  public void register(PrintUser user) throws UnsupportedEncodingException, NoSuchAlgorithmException {
    setUserPassword(user);
    dao.register(user);
  }

  @Override
  @Transactional(readOnly = true)
  public UserDetails loadUserByUsername(String name) throws UsernameNotFoundException {
    PrintUser user = dao.getUserByName(name);
    if (user != null) {
      return new PrintUserData(user, true, true, true, dao.getUserAuthorities(user));
    }
    return null;
  }
}
