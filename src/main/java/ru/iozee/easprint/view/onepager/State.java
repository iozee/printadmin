package ru.iozee.easprint.view.onepager;

import javax.annotation.PostConstruct;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import java.io.Serializable;

@Named
@ViewScoped
public class State implements Serializable {

  private enum Page {
    ORDERS
  }

  @PostConstruct
  public void init() {
    page = "orders";
  }

  private String page;

  public String getPage() {
    return page;
  }

  public void setPage(String page) {
    this.page = page;
  }
}
