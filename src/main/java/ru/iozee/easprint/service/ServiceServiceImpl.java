package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.dao.*;
import ru.iozee.easprint.model.*;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.Iterator;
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
  public List<Service> getAll() {
    return serviceDao.getAll();
  }

  @Override
  public List<Service> getAllByCriteria(DataGridSortWrapper wrapper) {
    return serviceDao.getAllByCriteria(wrapper);
  }

  @Override
  public Service create(Service service) {
    setSummaryName(service);
    return serviceDao.create(service);
  }

  private void setSummaryName(Service service) {
    List<String> paramsList = new ArrayList<String>();
    if (service.getColor() != null) {
      paramsList.add("цвет: " + service.getColor().getName());
    }
    if (service.getSizeH() != null && service.getSizeW() != null) {
      paramsList.add(service.getSizeW() + "x" + service.getSizeH());
    }
    if (service.getFormat() != null) {
      paramsList.add(service.getFormat().getName() + " [" + service.getFormat().getSize() + "]");
    }
    if (service.getDensity() != null) {
      paramsList.add(service.getDensity().getDensity() + " г./м.");
    }
    if (service.getResolution() != null) {
      paramsList.add(service.getResolution() + " dpi");
    }
    if (service.getMaterial() != null) {
      paramsList.add(service.getMaterial().getName().toLowerCase());
    }
    if (!paramsList.isEmpty()) {
      String summaryName = service.getName();
      summaryName += " (";
      StringBuilder stringBuilder = new StringBuilder(summaryName);
      Iterator<String> iterator = paramsList.iterator();
      while (iterator.hasNext()) {
        stringBuilder.append(iterator.next());
        if (iterator.hasNext()) {
          stringBuilder.append(", ");
        } else {
          stringBuilder.append(")");
        }
      }
      service.setSummaryName(stringBuilder.toString());
    }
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
    return serviceDao.getByName(name);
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
  public ServiceUnit getServiceUnitByCode(String submittedValue) {
    return serviceUnitDao.getUnitByCode(submittedValue);
  }

  @Override
  public List<ServiceAttributeColor> getAllColors() {
    return serviceColorDao.getAll();
  }

  @Override
  public ServiceAttributeColor getColorByName(String name) {
    return serviceColorDao.getByName(name);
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
  public List<ServiceAttributeMaterial> getAllMaterials() {
    return materialDao.getAll();
  }

  @Override
  public ServiceAttributeMaterial getMaterialByCode(String name) {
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
  public List<ServiceAttributeSet> getAllServiceAttributeSets() {
    return serviceAttributeSetDao.getAll();
  }

  @Override
  public ServiceAttributeSet getAttributeSetByName(String name) {
    return serviceAttributeSetDao.getByName(name);
  }
}
