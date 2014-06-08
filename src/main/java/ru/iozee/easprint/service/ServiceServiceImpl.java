package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.dao.ServiceDao;
import ru.iozee.easprint.model.Service;

import javax.transaction.Transactional;
import java.util.List;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@org.springframework.stereotype.Service
@Transactional
public class ServiceServiceImpl implements ServiceService {

  @Autowired
  private ServiceDao dao;

  public ServiceDao getDao() {
    return dao;
  }

  public void setDao(ServiceDao dao) {
    this.dao = dao;
  }

  @Override
  public List<Service> getAll() {
    return dao.getAll();
  }

  @Override
  public List<Service> getAllByCriteria(DataGridSortWrapper wrapper) {
    return dao.getAllByCriteria(wrapper);
  }

  @Override
  public void create(Service service) {
    dao.create(service);
  }

  @Override
  public int getAllCount() {
    return dao.getAllRowCount();
  }

  @Override
  public void update(Service service) {
    dao.update(service);
  }

  @Override
  public void delete(Service service) {
    dao.delete(service);
  }

  @Override
  public Service getServiceByName(String name) {
    return dao.getServiceByName(name);
  }
}
