package ru.iozee.easprint.service;

import ru.iozee.common.service.CrudService;
import ru.iozee.common.service.LazyViewService;
import ru.iozee.easprint.model.*;

import java.util.List;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
public interface ServiceService extends CrudService<Service>, LazyViewService<Service> {
  Service getServiceByName(String name);

  List<ServiceUnit> getAllServiceUnits();

  void delete(ServiceUnit serviceUnit);

  ServiceUnit getServiceUnitByCode(String submittedValue);

  List<ServiceAttributeColor> getAllColors();

  ServiceAttributeColor getColorByName(String code);

  List<ServiceAttributeFormat> getAllFormats();

  ServiceAttributeFormat getFormatByCode(String code);

  List<ServiceAttributeDensity> getAllDensitites();

  ServiceAttributeDensity getDensityByValue(String value);

  List<Material> getAllMaterials();

  Material getMaterialByCode(String code);

  void createServiceWithPrices(Service service, List<ServiceAmountPrice> serviceAmountPrices);

  List<ServiceAttributeSet> getAllServiceAttributeSets();

  ServiceAttributeSet getAttributeSetByName(String name);

  List<Service> getAllServices();
}
