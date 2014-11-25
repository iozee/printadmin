package ru.iozee.common;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.web.context.ServletContextAware;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpSession;

/**
 * @author izerenev
 *         Date: 10.04.2014
 */
public class IozeeApplication implements ApplicationContextAware, ServletContextAware {

  private static ApplicationContext APPLICATION_CONTEXT;

  private static ServletContext SERVLET_CONTEXT;

  private IozeeApplication() {
    //Locale.setDefault(new Locale("ru"));
  }

  @Override
  public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
    APPLICATION_CONTEXT = applicationContext;
  }

  public static ApplicationContext getApplicationContext() {
    return APPLICATION_CONTEXT;
  }

  public static ServletContext getServletContext() {
    return SERVLET_CONTEXT;
  }

  @Override
  public void setServletContext(ServletContext servletContext) {
    SERVLET_CONTEXT = servletContext;
  }

  public static Object getBean(String beanName) {
    return APPLICATION_CONTEXT.getBean(beanName);
  }

  public static HttpSession getSession() {
    return ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest().getSession(true);
  }
}
