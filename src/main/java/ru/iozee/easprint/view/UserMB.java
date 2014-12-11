package ru.iozee.easprint.view;

import com.google.common.base.Strings;
import org.springframework.security.core.context.SecurityContextHolder;
import ru.iozee.common.model.User;
import ru.iozee.common.service.UserService;
import ru.iozee.common.utils.ViewUtils;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 25.11.2014
 */
@ManagedBean
@ViewScoped
public class UserMB implements Serializable {

  @ManagedProperty(value = "#{userService}")
  private UserService userService;

  private String username;

  private String password;

  private static final int idleTimeout = 1000 * 60 * 30; // 30 min

  private final int countdown = 120;  // 120 sec

  public User getCurrentUser() {
    return userService.getCurrentUser();
  }

  public int getIdleTimeout() {
    return idleTimeout;
  }

  public int getCountdown() {
    return countdown;
  }

  public String getUsername() {
    return username;
  }

  public String getPassword() {
    return password;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public void setPassword(String password) {
    this.password = password;
  }

  public UserService getUserService() {
    return userService;
  }

  public void setUserService(UserService userService) {
    this.userService = userService;
  }

  public String login() throws ServletException, IOException {
    ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
    RequestDispatcher dispatcher = ((ServletRequest) context.getRequest()).getRequestDispatcher("/printAdminLogin");
    dispatcher.forward((ServletRequest) context.getRequest(), (ServletResponse) context.getResponse());
    FacesContext.getCurrentInstance().responseComplete();
    return null;
  }

  public void logout() {
    SecurityContextHolder.clearContext();
    try {
      FacesContext.getCurrentInstance().getExternalContext().redirect("login");
    } catch (IOException e) {
      ViewUtils.showError();
    }
  }

  public void onIdle() {
    String script = "PF('idleTimerKnob').setValue(" + countdown + ");" +
        "PF('idleTimerDialog').show();" +
        "PF('idleTimer').start();";
    ViewUtils.executeJavaScript(script);
  }

  public void onActive() {
    String script = "PF('idleTimerKnob').setValue(" + countdown + ");" +
        "PF('idleTimerDialog').hide();" +
        "PF('idleTimer').stop(true);";
    ViewUtils.executeJavaScript(script);
  }

  public String getErrorCode() {
    FacesContext context = FacesContext.getCurrentInstance();
    Map<String, Object> requestMap = context.getExternalContext().getRequestMap();
    Object errorCode = requestMap.get("javax.servlet.error.status_code");
    if (errorCode != null && !Strings.isNullOrEmpty(errorCode.toString())) {
      return errorCode.toString();
    }
    return null;
  }
}
