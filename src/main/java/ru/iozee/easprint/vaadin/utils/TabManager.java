package ru.iozee.easprint.vaadin.utils;

import com.vaadin.ui.Component;
import com.vaadin.ui.TabSheet;

import java.util.HashMap;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 11.08.2014
 */
public class TabManager {

  private TabSheet tabSheet;

  // map to keep track of already open tabs
  private final Map<Integer, TabSheet.Tab> tabMap = new HashMap<Integer, TabSheet.Tab>();

  public TabManager(TabSheet tabSheet) {
    this.tabSheet = tabSheet;
  }

  public void closeTab(Component tabContent) {
    TabSheet.Tab tab = tabSheet.getTab(tabContent);
    tabMap.remove(Integer.valueOf(tab.getId()));
    tabSheet.removeTab(tab);
  }

  public void closeCurrentTab() {
    closeTab(tabSheet.getSelectedTab());
  }

  public Map<Integer, TabSheet.Tab> getTabMap() {
    return tabMap;
  }
}
