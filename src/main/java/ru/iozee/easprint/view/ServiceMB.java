package ru.iozee.easprint.view;

import org.primefaces.context.RequestContext;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.springframework.stereotype.Component;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.service.ServiceService;

import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.util.*;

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

  private ServiceKind serviceKind;

  private Map<String, Set<String>> serviceKindAttributes = new HashMap<String, Set<String>>();

  {
    // list of services and their attrs
    addServiceAttrs("largeFormat", ServiceAttributeConstants.SERVICE_ATTR_SIZE, ServiceAttributeConstants.SERVICE_ATTR_DENSITY, ServiceAttributeConstants.SERVICE_ATTR_MATERIAL);
    addServiceAttrs("cutting", ServiceAttributeConstants.SERVICE_ATTR_SYMBOL_HEIGHT);
    addServiceAttrs("silk", ServiceAttributeConstants.SERVICE_ATTR_COLOR, ServiceAttributeConstants.SERVICE_ATTR_SIZE, ServiceAttributeConstants.SERVICE_ATTR_FORMAT);
    addServiceAttrs("stamping", ServiceAttributeConstants.SERVICE_ATTR_FORMAT);
    addServiceAttrs("padPrinting", ServiceAttributeConstants.SERVICE_ATTR_COLOR);
  }

  private void addServiceAttrs(String service, String... attrs) {
    Set<String> attrSet = new HashSet<String>();
    Collections.addAll(attrSet, attrs);
    serviceKindAttributes.put(service, attrSet);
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
    serviceKind = null;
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

  public ServiceAttributeColor getColorByCode(String code) {
    return serviceService.getColorByCode(code);
  }

  public ServiceAttributeFormat getFormatByCode(String code) {
    return serviceService.getFormatByCode(code);
  }

  public ServiceAttributeDensity getDensityByValue(String value) {
    return serviceService.getDensityByValue(value);
  }

  public ServiceKind getServiceKindByCode(String code) {
    return serviceService.getServiceKindByCode(code);
  }

  private void updateServiceUnit() {
    if (serviceUnit == null) {
      ViewUtils.showMessage("Произошла ошибка");
      return;
    }
    serviceService.update(serviceUnit);
    ViewUtils.showMessage("Изменения сохранены");
  }

  public List<ServiceAttributeColor> getAllColors() {
    return serviceService.getAllColors();
  }

  public List<ServiceAttributeFormat> getAllFormats() {
    return serviceService.getAllFormats();
  }

  public List<ServiceAttributeDensity> getAllDensities() {
    return serviceService.getAllDensitites();
  }

  public List<ServiceKind> getAllServiceKinds() {
    return serviceService.getAllServiceKinds();
  }

  public List<Material> getAllMaterials() {
    return serviceService.getAllMaterials();
  }

  public ServiceKind getServiceKind() {
    return serviceKind;
  }

  public void setServiceKind(ServiceKind serviceKind) {
    this.serviceKind = serviceKind;
  }

  public boolean isAttributeShown(String attribute) {
    if (serviceKind == null) {
      return false;
    }
    Set<String> attrs = serviceKindAttributes.get(serviceKind.getCode());
    return attrs != null && attrs.contains(attribute);
  }

  public Material getMaterialByCode(String code) {
    return serviceService.getMaterialByCode(code);
  }
}