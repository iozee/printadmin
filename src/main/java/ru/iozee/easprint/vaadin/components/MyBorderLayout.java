package ru.iozee.easprint.vaadin.components;

import com.vaadin.ui.Component;
import org.vaadin.addon.borderlayout.BorderLayout;

/**
 * @author izerenev
 *         Date: 06.08.2014
 */
public class MyBorderLayout extends BorderLayout {

  private BorderLayout.Constraint constraint = Constraint.CENTER;

  public void setConstraint(Constraint constraint) {
    this.constraint = constraint;
  }

  @Override
  public void addComponent(Component c) {
    super.addComponent(c, constraint);
  }
}
