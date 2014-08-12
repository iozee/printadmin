package ru.iozee.easprint.vaadin.components;

import com.jensjansson.pagedtable.ControlsLayout;
import com.jensjansson.pagedtable.PagedTable;
import com.vaadin.data.Container;
import com.vaadin.data.util.BeanItemContainer;
import com.vaadin.ui.AbstractOrderedLayout;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.service.ClientService;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 10.07.2014
 */
public class MyVaadinTable extends PagedTable {
  private Map<String, String> visibleColumns = new LinkedHashMap<String, String>();

  public MyVaadinTable(Container dataSource, AbstractOrderedLayout target) {
    setContainerDataSource(dataSource);
    init();
    target.addComponent(this);
    target.addComponent(initControls());
  }

  private void init() {
    setSizeFull();
    setSelectable(true);
    setImmediate(true);
    setPageLength(10);
    addVisibleColumn("name", "Имя");
    addVisibleColumn("email", "Email");
    addVisibleColumn("phoneFirst", "Телефон");
    addVisibleColumn("mobileFirst", "Моб. телефон");
    addVisibleColumn("ordersCount", "Количество заказов");
    processColumnsVisibility();
  }

  public void refresh(ClientService service) {
    BeanItemContainer<Client> dataSource = new BeanItemContainer<Client>(Client.class);
    dataSource.addAll(service.getAll());
    setContainerDataSource(dataSource);
    init();
  }

  private void addVisibleColumn(String columnName, String title) {
    visibleColumns.put(columnName, title);
  }

  /**
   * Called after all addVisibleColumn calls
   */
  private void processColumnsVisibility() {
    setVisibleColumns(visibleColumns.keySet().toArray());
    for (Map.Entry<String, String> entry : visibleColumns.entrySet()) {
      setColumnHeader(entry.getKey(), entry.getValue());
    }
  }

  private ControlsLayout initControls() {
    ControlsLayout controls = super.createControls();
    controls.getItemsPerPageLabel().setValue("показывать по:");
    controls.getBtnFirst().setVisible(false);
    controls.getBtnLast().setVisible(false);
    controls.getBtnNext().setCaption(">");
    controls.getBtnPrevious().setCaption("<");
    controls.getPageLabel().setVisible(false);
    controls.setMargin(true);
    return controls;
  }
}
