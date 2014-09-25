package ru.iozee.easprint.view.orders;

import java.util.ArrayList;
import java.util.List;

/**
 * @author izerenev
 *         Date: 17.09.2014
 */
public class PrintWork {

  public enum PrintColor {
    OFF("off", "Без печати"),
    FULL_COLOR("fullColor", "Полноцвет"),
    B_W("bw", "Черно-белая"),
    CMYK("cmyk", "Свои настройки");

    private String name;

    private String code;

    PrintColor(String code, String name) {
      this.name = name;
      this.code = code;
    }

    @Override
    public String toString() {
      return name;
    }

    public String getCode() {
      return code;
    }
  }

  private List<PrintColor> printTypes = new ArrayList<PrintColor>(4) {{
    add(PrintColor.OFF);
    add(PrintColor.FULL_COLOR);
    add(PrintColor.B_W);
    add(PrintColor.CMYK);
  }};

  private PrintColor facePrintType;

  private PrintColor backPrintType;

  private List<String> faceColors = new ArrayList<String>(4) {{
    /*add("c");
    add("m");
    add("y");
    add("k");*/
  }};

  private List<String> backColors = new ArrayList<String>(4) {{
    /*add("c");
    add("m");
    add("y");
    add("k");  */
  }};

  public List<String> getFaceColors() {
    return faceColors;
  }

  public void setFaceColors(List<String> faceColors) {
    this.faceColors = faceColors;
  }

  public List<String> getBackColors() {
    return backColors;
  }

  public void setBackColors(List<String> backColors) {
    this.backColors = backColors;
  }

  public PrintColor getFacePrintType() {
    return facePrintType;
  }

  public void setFacePrintType(PrintColor facePrintType) {
    this.facePrintType = facePrintType;
  }

  public List<PrintColor> getPrintTypes() {
    return printTypes;
  }

  public PrintColor getBackPrintType() {
    return backPrintType;
  }

  public void setBackPrintType(PrintColor backPrintType) {
    this.backPrintType = backPrintType;
  }
}
