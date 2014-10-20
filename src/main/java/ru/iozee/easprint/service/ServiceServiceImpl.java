package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.dao.*;
import ru.iozee.easprint.model.*;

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

  @Autowired
  private ServiceAttributeColorDao serviceColorDao;

  @Autowired
  private ServiceAttributeFormatDao serviceFormatDao;

  @Autowired
  private ServiceAttributeDensityDao serviceDensityDao;

  @Autowired
  private MaterialDao materialDao;

  @Autowired
  private ServiceAmountPriceDao serviceAmountPriceDao;

  @Autowired
  private ServiceAttributeSetDao serviceAttributeSetDao;

  @Override
  public Service getById(int id) {
    return serviceDao.getById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Service> getAll() {
    return serviceDao.getAll();
  }

  @Override
  @Transactional(readOnly = true)
  public List<Service> getAllByCriteria(DataGridSortWrapper wrapper) {
    return serviceDao.getAllByCriteria(wrapper);
  }

  @Override
  public Service create(Service service) {
    return serviceDao.create(service);
  }

  @Override
  @Transactional(readOnly = true)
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
  @Transactional(readOnly = true)
  public List<ServiceUnit> getAllServiceUnits() {
    return serviceUnitDao.getAll();
  }

  @Override
  public void delete(ServiceUnit serviceUnit) {
    serviceUnitDao.delete(serviceUnit);
  }

  @Override
  @Transactional(readOnly = true)
  public ServiceUnit getServiceUnitById(int id) {
    return serviceUnitDao.getById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<ServiceAttributeColor> getAllColors() {
    return serviceColorDao.getAll();
  }

  @Override
  @Transactional(readOnly = true)
  public ServiceAttributeColor getColorById(int id) {
    return serviceColorDao.getById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<ServiceAttributeFormat> getAllFormats() {
    return serviceFormatDao.getAll();
  }

  @Override
  @Transactional(readOnly = true)
  public ServiceAttributeFormat getFormatById(int id) {
    return serviceFormatDao.getById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<ServiceAttributeDensity> getAllDensitites() {
    return serviceDensityDao.getAll();
  }

  @Override
  @Transactional(readOnly = true)
  public ServiceAttributeDensity getDensityById(int id) {
    return serviceDensityDao.getById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Material> getAllMaterials() {
    return materialDao.getAll();
  }

  @Override
  @Transactional(readOnly = true)
  public Material getMaterialById(int id) {
    return materialDao.getById(id);
  }

  @Override
  public void createServiceWithPrices(Service service, List<ServiceAmountPrice> serviceAmountPrices) {
    create(service);
    for (ServiceAmountPrice serviceAmountPrice : serviceAmountPrices) {
      serviceAmountPrice.setService(service);
      serviceAmountPriceDao.create(serviceAmountPrice);
    }
    serviceDao.refresh(service);
  }

  @Override
  @Transactional(readOnly = true)
  public List<ServiceAttributeSet> getAllServiceAttributeSets() {
    return serviceAttributeSetDao.getAll();
  }

  @Override
  @Transactional(readOnly = true)
  public ServiceAttributeSet getAttributeSetById(int id) {
    return serviceAttributeSetDao.getById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Service> getAllServices() {
    return serviceDao.getAllServices();
  }
}
