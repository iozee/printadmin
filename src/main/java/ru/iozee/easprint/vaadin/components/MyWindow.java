package ru.iozee.easprint.vaadin.components;

import com.vaadin.ui.AbstractOrderedLayout;
import com.vaadin.ui.Button;
import com.vaadin.ui.VerticalLayout;
import com.vaadin.ui.Window;

/**
 * @author izerenev
 *         Date: 10.07.2014
 */
public class MyWindow extends Window {
  private AbstractOrderedLayout layout;

  public MyWindow() {
    center();
    setModal(true);
    layout = new VerticalLayout();
    layout.setMargin(true);
    setContent(layout);
  }

  public void addSaveButton(Button.ClickListener listener) {
    Button saveButton = new Button("Сохранить");
    saveButton.addClickListener(listener);

    Button closeButton = new Button("Закрыть");
    closeButton.addClickListener(new Button.ClickListener() {
      @Override
      public void buttonClick(Button.ClickEvent clickEvent) {
        close();
      }
    });
    layout.addComponent(saveButton);
    layout.addComponent(closeButton);
  }

  public MyWindow(String caption) {
    this();
    setCaption(caption);
  }

  public AbstractOrderedLayout getLayout() {
    return layout;
  }
}
