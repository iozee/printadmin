package ru.iozee.easprint.view;

import org.primefaces.context.RequestContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import ru.iozee.common.utils.ViewUtils;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.util.HashMap;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 24.06.2014
 */
@ManagedBean
@ViewScoped
@Component
public class PanelManagerMB {

  private static final Logger LOG = LoggerFactory.getLogger(PanelManagerMB.class);

  private PanelManagerMB() {
    panels.put(PanelCode.ORDERS, new Panel(PanelCode.ORDERS));
    panels.put(PanelCode.CLIENTS, new Panel(PanelCode.CLIENTS));
    panels.put(PanelCode.SERVICES, new Panel(PanelCode.SERVICES));
  }

  private final Map<String, Panel> panels = new HashMap<String, Panel>();

  public interface PanelCode {
    String ORDERS = "ordersPanel";
    String CLIENTS = "clientsPanel";
    String SERVICES = "servicesPanel";
  }

  private class Panel {
    private Panel(String code) {
      this.code = code;
    }

    private String code;

    private boolean isRendered;

    private boolean isVisible;

    private boolean isVisible() {
      return isVisible;
    }

    private boolean isRendered() {
      return isRendered;
    }

    public String getCode() {
      return code;
    }

    private void setRendered(boolean isRendered) {
      this.isRendered = isRendered;
    }

    private void setVisible(boolean isVisible) {
      this.isVisible = isVisible;
    }
  }

  public boolean isPanelRendered(String code) {
    return panels.get(code).isRendered();
  }

  public boolean isPanelVisible(String code) {
    return panels.get(code).isVisible();
  }

  public void renderPanel(String code) {
    panels.get(code).setRendered(true);
  }

  public void hidePanel(String code) {
    panels.get(code).setVisible(false);
  }

  public void showPanel(String code, String updateIds) {
    // hide all visible panels except this one
    StringBuilder execute = new StringBuilder();
    for (Panel panel : panels.values()) {
      if (panel.isVisible() && !panel.getCode().equals(code)) {
        panel.setVisible(false);
        execute.append("document.getElementById('").append(panel.getCode()).append("Inner').setAttribute('style', 'display:none !important');");
      }
    }
    RequestContext.getCurrentInstance().execute(execute.toString());
    Panel targetPanel = panels.get(code);
    boolean wasRendered = targetPanel.isRendered();
    boolean wasVisible = targetPanel.isVisible();
    targetPanel.setRendered(true);
    targetPanel.setVisible(true);

    if (!wasRendered) {
      // if it's queried for the first time
      RequestContext.getCurrentInstance().update(code);
      ViewUtils.showMessage("Rendering " + code);
    } else {
      // else just update the content
      RequestContext.getCurrentInstance().update(updateIds);
      ViewUtils.showMessage("Updating " + updateIds);
      if (!wasVisible) {
        // and showing it if it was hidden
        RequestContext.getCurrentInstance().execute("document.getElementById('" + targetPanel.getCode() + "Inner').setAttribute('style', 'display:block !important');");
        ViewUtils.showMessage("and showing it");
      }
    }
  }
}
