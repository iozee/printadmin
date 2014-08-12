package ru.iozee.easprint.vaadin.utils;

import com.vaadin.ui.AbstractOrderedLayout;
import org.vaadin.alump.fancylayouts.FancyNotifications;
import ru.iozee.common.IozeeApplication;
import ru.iozee.easprint.vaadin.VaadinUI;

/**
 * @author izerenev
 *         Date: 06.08.2014
 */
public class Notifier {

  private Notifier() {
  }

  private final static FancyNotifications notifications;

  static {
    notifications = new FancyNotifications();
  }

  public static void notify(String message) {
    AbstractOrderedLayout layout = (AbstractOrderedLayout) IozeeApplication.getSession().getAttribute(VaadinUI.SessionParamKey.ROOT_LAYOUT.getParamName());
    if (layout == null) {
      throw new IllegalStateException("Root layout not initialized");
    }
    layout.addComponent(notifications);
    notifications.setClickClose(true);
    notifications.setCloseTimeout(3000);
    notifications.showNotification(layout, message);
  }

  public static void notifyChanged() {
    notify("Изменения сохранены");
  }
}
