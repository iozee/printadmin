package ru.iozee.common.view;

import javax.faces.bean.ApplicationScoped;
import javax.inject.Named;
import java.util.Date;

/**
 * @author izerenev
 *         Date: 18.12.2014
 */
@Named
@ApplicationScoped
public class ApplicationMB {

  private long startupDate;

  private ApplicationMB() {
    startupDate = new Date().getTime();
  }

  public long getStartupDate() {
    return startupDate;
  }
}
