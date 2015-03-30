package ru.iozee.easprint.view;

import org.primefaces.model.LazyDataModel;
import ru.iozee.common.MyBeansFactory;
import ru.iozee.common.criteria.ServiceCriteria;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.service.ServiceService;

import javax.annotation.PostConstruct;
import javax.faces.view.ViewScoped;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class ServiceMB implements Serializable {

  private Service service;

  private ServiceService serviceService;

  private LazyDataModel<Service> lazyDataModel;

  @PostConstruct
  public void init() {
    serviceService = MyBeansFactory.getInstance().getServiceService();
  }

  public Service getService() {
    return service;
  }

  public void setService(Service service) {
    this.service = service;
  }

  public List<Service> getAllServices() {
    return serviceService.getAllByCriteria(new ServiceCriteria());
  }
}