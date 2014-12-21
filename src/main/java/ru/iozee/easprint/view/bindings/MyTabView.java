package ru.iozee.easprint.view.bindings;

import org.primefaces.component.selectonemenu.SelectOneMenu;
import org.primefaces.context.RequestContext;

import javax.faces.event.AjaxBehaviorEvent;
import javax.inject.Named;
import java.io.Serializable;

/**
 * @author izerenev
 *         Date: 19.12.2014
 */
@Named
public class MyTabView implements Serializable {

  public void facePrintOptionChange(AjaxBehaviorEvent event) {
    change(event, "face");
  }


  public void backPrintOptionChange(AjaxBehaviorEvent event) {
    change(event, "back");
  }

  private void change(AjaxBehaviorEvent event, String prefix) {
    RequestContext.getCurrentInstance().update(((SelectOneMenu) event.getSource()).getClientId().replace(prefix + "Print", prefix + "Cmyk"));
  }

}
