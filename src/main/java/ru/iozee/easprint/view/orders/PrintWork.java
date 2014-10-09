package ru.iozee.easprint.view.orders;

import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.view.orders.enums.PrintOption;

import java.util.ArrayList;
import java.util.List;

/**
 * Агргатор по печати - по лицевой и обратной стороне
 *
 * @author izerenev
 *         Date: 17.09.2014
 */
public class PrintWork {

  private Service service;

  public PrintWork(Service service) {
    this.service = service;
  }

  private List<PrintOption> printOptions = new ArrayList<PrintOption>(4) {{
    add(PrintOption.NO_PRINT);
    add(PrintOption.FULL_COLOR);
    add(PrintOption.B_W);
    add(PrintOption.CMYK);
  }};

  private PrintOption printOption;

  private List<String> colors = new ArrayList<String>(4);

  public List<String> getColors() {
    return colors;
  }

  public void setColors(List<String> colors) {
    this.colors = colors;
  }

  public PrintOption getPrintOption() {
    return printOption;
  }

  public void setPrintOption(PrintOption printOption) {
    this.printOption = printOption;
  }

  public List<PrintOption> getPrintOptions() {
    return printOptions;
  }

  public Service getService() {
    return service;
  }
}
