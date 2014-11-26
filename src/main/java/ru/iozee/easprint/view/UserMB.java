package ru.iozee.easprint.view;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import ru.iozee.common.service.UserService;

import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;

/**
 * @author izerenev
 *         Date: 25.11.2014
 */
@ManagedBean
@ViewScoped
@Component
public class UserMB {

  @Qualifier("printUserServiceImpl")
  @Resource
  private UserService userService;

  public boolean hasAnyRole(String rolesCommaSeparated) {
    rolesCommaSeparated = rolesCommaSeparated.replace(" ", "");
    return userService.hasAnyRole(rolesCommaSeparated.split(","));
  }
}
