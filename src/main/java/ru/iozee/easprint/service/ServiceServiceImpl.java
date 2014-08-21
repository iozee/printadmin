package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.dao.ServiceDao;
import ru.iozee.easprint.dao.ServiceUnitDao;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.model.ServiceUnit;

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
  private ServiceDao serviceDao;

  @Autowired
  private ServiceUnitDao serviceUnitDao;

  public ServiceDao getServiceDao() {
    return serviceDao;
  }

  public void setServiceDao(ServiceDao serviceDao) {
    this.serviceDao = serviceDao;
  }

  @Override
  public List<Service> getAll() {
    return serviceDao.getAll();
  }

  @Override
  public List<Service> getAllByCriteria(DataGridSortWrapper wrapper) {
    return serviceDao.getAllByCriteria(wrapper);
  }

  @Override
  public Service create(Service service) {
    return serviceDao.create(service);
  }

  @Override
  public int getAllCount() {
    return serviceDao.getAllRowCount();
  }

  @Override
  public void update(Service service) {
    serviceDao.update(service);
  }

  @Override
  public void delete(Service service) {
    serviceDao.delete(service);
  }

  @Override
  public Service getServiceByName(String name) {
    return serviceDao.getServiceByName(name);
  }

  public ServiceUnitDao getServiceUnitDao() {
    return serviceUnitDao;
  }

  public void setServiceUnitDao(ServiceUnitDao serviceUnitDao) {
    this.serviceUnitDao = serviceUnitDao;
  }

  @Override
  public List<ServiceUnit> getAllServiceUnits() {
    return serviceUnitDao.getAll();
  }

  @Override
  public void delete(ServiceUnit serviceUnit) {
    serviceUnitDao.delete(serviceUnit);
  }

  @Override
  public void createServiceUnit(ServiceUnit unit) {
    serviceUnitDao.create(unit);
  }

  @Override
  public ServiceUnit getServiceUnitByName(String submittedValue) {
    return serviceUnitDao.getUnitByName(submittedValue);
  }

  @Override
  public void update(ServiceUnit serviceUnit) {
    serviceUnitDao.update(serviceUnit);
  }
}
