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
    update(event, "face", "Print", "Cmyk");
  }

  public void backPrintOptionChange(AjaxBehaviorEvent event) {
    update(event, "back", "Print", "Cmyk");
  }

  private void update(AjaxBehaviorEvent event, String prefix, String postfix1, String postfix2) {
    RequestContext.getCurrentInstance().update(((SelectOneMenu) event.getSource()).getClientId().replace(prefix + postfix1, prefix + postfix2));
  }

  public void updateLaminationTypes(AjaxBehaviorEvent event) {
    update(event, "lamination", "Option", "Type");
  }

}
