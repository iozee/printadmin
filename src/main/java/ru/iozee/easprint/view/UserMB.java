package ru.iozee.easprint.view;

import com.google.common.base.Strings;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import ru.iozee.common.service.UserService;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.easprint.model.PrintUser;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import java.io.IOException;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 25.11.2014
 */
@ManagedBean
@ViewScoped
public class UserMB {

  @ManagedProperty(value = "#{userService}")
  private UserService<PrintUser> userService;

  @ManagedProperty(value = "#{authenticationManager}")
  private AuthenticationManager authenticationManager;

  private String username;

  private String password;

  private static final int idleTimeout = 1000 * 60 * 30; // 30 min

  private final int countdown = 120;  // 120 sec

  public PrintUser getCurrentUser() {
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

  public UserService<PrintUser> getUserService() {
    return userService;
  }

  public void setUserService(UserService<PrintUser> userService) {
    this.userService = userService;
  }

  public AuthenticationManager getAuthenticationManager() {
    return authenticationManager;
  }

  public void setAuthenticationManager(AuthenticationManager authenticationManager) {
    this.authenticationManager = authenticationManager;
  }

  public String login() {
    try {
      Authentication request = new UsernamePasswordAuthenticationToken(username, password);
      Authentication result = authenticationManager.authenticate(request);
      SecurityContextHolder.getContext().setAuthentication(result);
    } catch (BadCredentialsException e) {
      ViewUtils.showError("Неверно указан логин или пароль");
      return null;
    }
    return "index?faces-redirect=true";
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
