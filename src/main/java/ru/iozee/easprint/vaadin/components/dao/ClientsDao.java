package ru.iozee.easprint.vaadin.components.dao;

import com.vaadin.annotations.PreserveOnRefresh;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.vaadin.addons.lazycontainer.DAO;
import org.vaadin.addons.lazycontainer.OrderByColumn;
import org.vaadin.addons.lazycontainer.SearchCriteria;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.service.ClientService;

import java.util.List;

/**
 * @author izerenev
 *         Date: 12.08.2014
 */
@org.springframework.stereotype.Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
@PreserveOnRefresh
public class ClientsDao implements DAO<Client> {

  @Autowired
  private ClientService clientService;

  @Override
  public int count(SearchCriteria searchCriteria) {
    // TODO: here we fetch count of rows from database (based on the search criteria)
    return 10;
  }

  @Override
  public List<Client> find(SearchCriteria searchCriteria, int i, int i1, List<OrderByColumn> list) {
    return clientService.getAll();
  }
}
