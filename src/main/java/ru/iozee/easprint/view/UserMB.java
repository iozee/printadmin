package ru.iozee.easprint.view;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import ru.iozee.common.service.UserService;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.easprint.model.PrintUser;

import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import java.io.IOException;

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
  private UserService<PrintUser> userService;

  public PrintUser getCurrentUser() {
    return userService.getCurrentUser();
  }

  public void onUserIdle() {
    ViewUtils.showMessage("Hey man! Are you there?");
  }

  public void onUserActive() {
    ViewUtils.showMessage("Oh, hi!");
  }

  public void redirectToLoginPage() {
    SecurityContextHolder.clearContext();
    try {
      FacesContext.getCurrentInstance().getExternalContext().redirect("login");
    } catch (IOException e) {
      ViewUtils.showError();
    }
  }
}
