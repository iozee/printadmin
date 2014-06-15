package ru.iozee.easprint.view;

import org.primefaces.context.RequestContext;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.springframework.stereotype.Component;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.model.ServiceUnit;
import ru.iozee.easprint.service.ServiceService;

import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@ManagedBean
@ViewScoped
@Component
public class ServiceMB {

  private Service service;

  @Resource
  private ServiceService serviceService;

  private LazyDataModel<Service> lazyDataModel;

  private ServiceUnit serviceUnit;

  public ServiceService getServiceService() {
    return serviceService;
  }

  public void setServiceService(ServiceService serviceService) {
    this.serviceService = serviceService;
  }

  public Service getService() {
    if (service == null) {
      service = new Service();
    }
    return service;
  }

  public void setService(Service service) {
    this.service = service;
  }

  public void resetService() {
    service = new Service();
  }

  public void resetServiceUnit() {
    serviceUnit = new ServiceUnit();
  }

  public LazyDataModel<Service> getLazyDataModel() {
    if (lazyDataModel == null && serviceService != null) {
      lazyDataModel = new LazyDataModel<Service>() {
        @Override
        public List<Service> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
          List<Service> result = serviceService.getAllByCriteria(new DataGridSortWrapper(first, pageSize, sortField, sortOrder, filters, Service.class));
          lazyDataModel.setRowCount(serviceService.getAllCount());
          return result;
        }
      };
    }
    return lazyDataModel;
  }

  public void setLazyDataModel(LazyDataModel<Service> lazyDataModel) {
    this.lazyDataModel = lazyDataModel;
  }

  public void deleteService() {
    if (service == null) {
      ViewUtils.showMessage("Произошла ошибка");
      return;
    }
    serviceService.delete(service);
    ViewUtils.showMessage("Информация об услуге удалена");
  }

  public void updateService() {
    if (service == null) {
      ViewUtils.showMessage("Произошла ошибка");
      return;
    }
    serviceService.update(service);
    ViewUtils.showMessage("Изменения сохранены");
  }

  public void createService() {
    if (service == null) {
      ViewUtils.showMessage("Произошла ошибка");
      return;
    }
    serviceService.create(service);
    resetService();
    RequestContext.getCurrentInstance().execute("PF('addServiceDialog').hide();");
    ViewUtils.showMessage("Услуга добавлена");
  }

  private void createServiceUnit() {
    if (serviceUnit == null) {
      ViewUtils.showMessage("Произошла ошибка");
      return;
    }
    serviceService.createServiceUnit(serviceUnit);
    resetServiceUnit();
    RequestContext.getCurrentInstance().execute("PF('addServiceUnitDialog').hide();");
    ViewUtils.showMessage("Единица измерения добавлена");
  }

  public List<Service> getAllServices() {
    return serviceService.getAll();
  }

  public Service getServiceByName(String name) {
    return serviceService.getServiceByName(name);
  }

  public List<ServiceUnit> getAllServiceUnits() {
    return serviceService.getAllServiceUnits();
  }

  public ServiceUnit getServiceUnit() {
    return serviceUnit;
  }

  public void setServiceUnit(ServiceUnit serviceUnit) {
    this.serviceUnit = serviceUnit;
  }

  private void deleteServiceUnit() {
    serviceService.delete(serviceUnit);
    ViewUtils.showMessage("Информация об услуге удалена");
  }

  public ServiceUnit getServiceUnitByName(String submittedValue) {
    return serviceService.getServiceUnitByName(submittedValue);
  }

  private void updateServiceUnit() {
    if (serviceUnit == null) {
      ViewUtils.showMessage("Произошла ошибка");
      return;
    }
    serviceService.update(serviceUnit);
    ViewUtils.showMessage("Изменения сохранены");
  }
}
