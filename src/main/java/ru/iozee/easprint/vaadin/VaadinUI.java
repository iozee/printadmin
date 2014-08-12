package ru.iozee.easprint.vaadin;

import com.vaadin.annotations.PreserveOnRefresh;
import com.vaadin.annotations.Title;
import com.vaadin.data.util.AbstractBeanContainer;
import com.vaadin.event.ItemClickEvent;
import com.vaadin.server.VaadinRequest;
import com.vaadin.server.VaadinSession;
import com.vaadin.ui.Component;
import com.vaadin.ui.TabSheet;
import com.vaadin.ui.UI;
import com.vaadin.ui.VerticalLayout;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.vaadin.addon.borderlayout.BorderLayout;
import org.vaadin.addons.lazycontainer.LazyBeanContainer;
import ru.iozee.common.IozeeApplication;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.service.ClientService;
import ru.iozee.easprint.vaadin.components.ClientsForm;
import ru.iozee.easprint.vaadin.components.MyBorderLayout;
import ru.iozee.easprint.vaadin.components.MyVaadinTable;
import ru.iozee.easprint.vaadin.components.dao.ClientsDao;
import ru.iozee.easprint.vaadin.components.dao.ClientsSearchCriteria;
import ru.iozee.easprint.vaadin.utils.TabManager;

import java.util.Locale;

/**
 * @author izerenev
 *         Date: 09.07.2014
 */
@org.springframework.stereotype.Component
@Title("PrintAdmin")
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
@PreserveOnRefresh
public class VaadinUI extends UI {

  public enum SessionParamKey {
    ROOT_LAYOUT("rootLayout");

    private String paramName;

    private SessionParamKey(String paramName) {
      this.paramName = paramName;
    }

    public String getParamName() {
      return paramName;
    }
  }

  private BorderLayout tableLayout;

  @Autowired
  private ClientService clientService;

  @Autowired
  private ClientsDao clientsDao;

  private TabManager tabManager;

  @Override
  protected void init(VaadinRequest request) {
    initLocale();
    initRootLayout();
    initCenter();
  }

  private void initLocale() {
    Locale locale = new Locale("ru");
    VaadinSession.getCurrent().setLocale(locale);
  }

  private void initCenter() {
    initClientsTabsheet();
  }

  private void initRootLayout() {
    VerticalLayout rootLayout = new VerticalLayout();
    rootLayout.setMargin(true);
    IozeeApplication.getSession().setAttribute(SessionParamKey.ROOT_LAYOUT.getParamName(), rootLayout);
    setContent(rootLayout);
    tableLayout = new MyBorderLayout();
    rootLayout.addComponent(tableLayout);
  }

  private void initClientsTabsheet() {
    VerticalLayout vl = new VerticalLayout();
    tableLayout.addComponent(vl, BorderLayout.Constraint.CENTER);
    final TabSheet tabSheet = new TabSheet();
    vl.addComponent(tabSheet);
    tabManager = new TabManager(tabSheet);

    VerticalLayout tab = new VerticalLayout();
    //BeanItemContainer<Client> dataSource = new BeanItemContainer<Client>(Client.class);
    LazyBeanContainer dataSource = new LazyBeanContainer(Client.class, clientsDao, new ClientsSearchCriteria());
    dataSource.setBeanIdResolver(new AbstractBeanContainer.BeanIdResolver() {
      @Override
      public Object getIdForBean(Object o) {
        return ((Client) o).getId();
      }
    });
    dataSource.addAll(clientService.getAll());

    final MyVaadinTable clientsTable = new MyVaadinTable(dataSource, tab);
    clientsTable.addItemClickListener(new ItemClickEvent.ItemClickListener() {
      @Override
      public void itemClick(ItemClickEvent itemClickEvent) {
        showClientInTab((Client) itemClickEvent.getItemId(), tabSheet, clientsTable);
      }
    });

    tabSheet.addTab(tab, "Все клиенты");
    tabSheet.setCloseHandler(new TabSheet.CloseHandler() {
      @Override
      public void onTabClose(TabSheet tabSheet, Component tabContent) {
        tabManager.closeTab(tabContent);
      }
    });
  }

  private void showClientInTab(Client item, TabSheet tabsheet, MyVaadinTable clientsTable) {
    if (!tabManager.getTabMap().isEmpty()) {
      TabSheet.Tab tab = tabManager.getTabMap().get(item.getId());
      if (tab != null) {
        tabsheet.setSelectedTab(tab);
        return;
      }
    }
    VerticalLayout clientLayout = new VerticalLayout();
    clientLayout.setMargin(true);
    tabsheet.addTab(clientLayout, "Клиент: " + item.getName());
    TabSheet.Tab tab = tabsheet.getTab(clientLayout);
    clientLayout.addComponent(new ClientsForm(item, clientLayout, clientsTable, clientService, tab, tabManager));
    tab.setClosable(true);
    tab.setId(String.valueOf(item.getId()));
    tabsheet.setSelectedTab(tab);
    tabManager.getTabMap().put(item.getId(), tab);
  }
}