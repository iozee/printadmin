package ru.iozee.easprint.service;

import ru.iozee.common.service.CrudService;
import ru.iozee.common.service.LazyViewService;
import ru.iozee.easprint.model.Service;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
public interface ServiceService extends CrudService<Service>, LazyViewService<Service> {
  Service getServiceByName(String name);
}
