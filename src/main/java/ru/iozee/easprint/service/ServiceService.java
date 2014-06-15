package ru.iozee.easprint.service;

import ru.iozee.common.service.CrudService;
import ru.iozee.common.service.LazyViewService;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.model.ServiceUnit;

import java.util.List;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
public interface ServiceService extends CrudService<Service>, LazyViewService<Service> {
  Service getServiceByName(String name);

  List<ServiceUnit> getAllServiceUnits();

  void delete(ServiceUnit serviceUnit);

  void createServiceUnit(ServiceUnit unit);

  ServiceUnit getServiceUnitByName(String submittedValue);

  void update(ServiceUnit serviceUnit);
}
