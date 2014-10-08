package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Propagation;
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
@Transactional(propagation = Propagation.MANDATORY)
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
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public List<Service> getAll() {
    return serviceDao.getAll();
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public List<Service> getAllByCriteria(DataGridSortWrapper wrapper) {
    return serviceDao.getAllByCriteria(wrapper);
  }

  @Override
  public Service create(Service service) {
    return serviceDao.create(service);
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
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
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public Service getServiceByName(String name) {
    return serviceDao.getByName(name);
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public List<ServiceUnit> getAllServiceUnits() {
    return serviceUnitDao.getAll();
  }

  @Override
  public void delete(ServiceUnit serviceUnit) {
    serviceUnitDao.delete(serviceUnit);
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public ServiceUnit getServiceUnitByCode(String submittedValue) {
    return serviceUnitDao.getUnitByCode(submittedValue);
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public List<ServiceAttributeColor> getAllColors() {
    return serviceColorDao.getAll();
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public ServiceAttributeColor getColorByName(String name) {
    return serviceColorDao.getByName(name);
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public List<ServiceAttributeFormat> getAllFormats() {
    return serviceFormatDao.getAll();
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public ServiceAttributeFormat getFormatByCode(String code) {
    return serviceFormatDao.getByName(code);
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public List<ServiceAttributeDensity> getAllDensitites() {
    return serviceDensityDao.getAll();
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public ServiceAttributeDensity getDensityByValue(String value) {
    return serviceDensityDao.getDensityByValue(value);
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public List<Material> getAllMaterials() {
    return materialDao.getAll();
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public Material getMaterialByCode(String name) {
    return materialDao.getByName(name);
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
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public List<ServiceAttributeSet> getAllServiceAttributeSets() {
    return serviceAttributeSetDao.getAll();
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public ServiceAttributeSet getAttributeSetByName(String name) {
    return serviceAttributeSetDao.getByName(name);
  }

  @Override
  @Transactional(propagation = Propagation.MANDATORY, readOnly = true)
  public List<Service> getAllServices() {
    return serviceDao.getAllServices();
  }
}
