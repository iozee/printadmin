package ru.iozee.easprint.view.bindings;

import org.primefaces.component.tabview.TabView;

import javax.annotation.PostConstruct;
import javax.inject.Named;
import java.io.Serializable;

/**
 * @author izerenev
 *         Date: 19.12.2014
 */
@Named
public class MyTabView implements Serializable {

  private TabView tabView;

  @PostConstruct
  public void init() {
    tabView = new TabView();
  }

  public TabView getTabView() {
    return tabView;
  }

  public void setTabView(TabView tabView) {
    this.tabView = tabView;
  }

}
