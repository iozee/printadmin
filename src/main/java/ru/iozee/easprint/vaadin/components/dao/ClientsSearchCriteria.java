package ru.iozee.easprint.vaadin.components.dao;

import org.vaadin.addons.lazycontainer.SearchCriteria;

/**
 * @author izerenev
 *         Date: 12.08.2014
 */
public class ClientsSearchCriteria implements SearchCriteria {
  @Override
  public int getLastCount() {
    return 0;
  }

  @Override
  public void setLastCount(int i) {

  }

  @Override
  public boolean isDirty() {
    return false;
  }

  @Override
  public void setDirty(boolean b) {

  }

  @Override
  public String getFilter() {
    return null;
  }

  @Override
  public void setFilter(String s) {

  }
}
