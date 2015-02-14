package ru.iozee.easprint.view.order;

import javax.faces.view.ViewScoped;
import javax.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author izerenev
 *         Date: 09.02.2015
 */
@Named
@ViewScoped
public class PrintWorkMB implements Serializable {

  private List<String> colors = new ArrayList<String>(4);

  private String printOption;

  public List<String> getColors() {
    return colors;
  }

  public void setColors(List<String> colors) {
    this.colors = colors;
  }

  public String getPrintOption() {
    return printOption;
  }

  public void setPrintOption(String printOption) {
    this.printOption = printOption;
  }
}
