package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.dao.*;
import ru.iozee.easprint.model.*;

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

  @Autowired
  private ServiceAttributeColorDao serviceColorDao;

  @Autowired
  private ServiceAttributeFormatDao serviceFormatDao;

  @Autowired
  private ServiceAttributeDensityDao serviceDensityDao;

  @Autowired
  private ServiceKindDao serviceKindDao;

  @Autowired
  private MaterialDao materialDao;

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
  public ServiceUnit getServiceUnitByName(String submittedValue) {
    return serviceUnitDao.getUnitByName(submittedValue);
  }

  @Override
  public void update(ServiceUnit serviceUnit) {
    serviceUnitDao.update(serviceUnit);
  }

  @Override
  public List<ServiceAttributeColor> getAllColors() {
    return serviceColorDao.getAll();
  }

  @Override
  public ServiceAttributeColor getColorByCode(String code) {
    return serviceColorDao.getColorByCode(code);
  }

  @Override
  public List<ServiceAttributeFormat> getAllFormats() {
    return serviceFormatDao.getAll();
  }

  @Override
  public ServiceAttributeFormat getFormatByCode(String code) {
    return serviceFormatDao.getByName(code);
  }

  @Override
  public List<ServiceAttributeDensity> getAllDensitites() {
    return serviceDensityDao.getAll();
  }

  @Override
  public ServiceAttributeDensity getDensityByValue(String value) {
    return serviceDensityDao.getDensityByValue(value);
  }

  @Override
  public List<ServiceKind> getAllServiceKinds() {
    return serviceKindDao.getAll();
  }

  @Override
  public ServiceKind getServiceKindByCode(String code) {
    return serviceKindDao.getServiceKindByCode(code);
  }

  @Override
  public List<Material> getAllMaterials() {
    return materialDao.getAll();
  }

  @Override
  public Material getMaterialByCode(String name) {
    return materialDao.getByName(name);
  }
}
