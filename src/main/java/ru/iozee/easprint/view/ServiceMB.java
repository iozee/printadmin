package ru.iozee.easprint.view;

import org.primefaces.context.RequestContext;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import ru.iozee.common.criteria.MyCriteria;
import ru.iozee.common.criteria.SQLEnum;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.service.ServiceService;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@ManagedBean
@ViewScoped
public class ServiceMB {

  private Service service;

  private Service subService;

  @ManagedProperty(value = "#{serviceService}")
  private ServiceService serviceService;

  private LazyDataModel<Service> lazyDataModel;

  private ServiceAmountPrice serviceAmountPrice;

  private final List<ServiceAmountPrice> serviceAmountPrices = new ArrayList<ServiceAmountPrice>();

  private int maxAmountToPrice;

  private int lastAmountPriceDelta;

  private final String attrColor = "0";

  public Service getService() {
    return service;
  }

  public ServiceService getServiceService() {
    return serviceService;
  }

  public void setServiceService(ServiceService serviceService) {
    this.serviceService = serviceService;
  }

  public void setService(Service service) {
    this.service = service;
  }

  public void resetService() {
    service = new Service();
    RequestContext.getCurrentInstance().update(":addServiceForm:addServiceDialog");
    serviceAmountPrices.clear();
  }

  public LazyDataModel<Service> getLazyDataModel() {
    if (lazyDataModel == null && serviceService != null) {
      lazyDataModel = new LazyDataModel<Service>() {
        @Override
        public List<Service> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
          // all root services
          List<Service> result = serviceService.getAllByCriteria(new MyCriteria(first, pageSize, sortField, sortOrder, filters).addCondition("parent", SQLEnum.IS_NULL));
          lazyDataModel.setRowCount(result.size());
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
      ViewUtils.showError();
      return;
    }
    serviceService.delete(service);
    ViewUtils.showMessage("Информация об услуге удалена");
  }

  public void updateService() {
    if (service == null) {
      ViewUtils.showError();
      return;
    }
    serviceService.update(service);
    ViewUtils.changesSavedMessage();
    RequestContext.getCurrentInstance().execute("formEdited = false;");
  }

  public void createService() {
    if (service == null) {
      ViewUtils.showError();
      return;
    }
    serviceService.createServiceWithPrices(service, serviceAmountPrices);
    resetService();
    RequestContext.getCurrentInstance().execute("PF('addServiceDialog').hide(); formEdited = false;");
    ViewUtils.showMessage("Услуга добавлена");
  }

  public List<Service> getAllServices() {
    return serviceService.getAllServices();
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

  public List<Material> getAllMaterials() {
    return serviceService.getAllMaterials();
  }

  /*
  public boolean isAttributeShown(String attribute) {
    ServiceAttributeSet attributeSet = service.getAttributeSet();
    for (ServiceAttributeSetLink attributeSetLink : attributeSet.getAttributeSetLinks()) {
      if (attribute.equals(attributeSetLink.getAttribute().getName())) {
        return true;
      }
    }
    return false;
  }

  public boolean isAttributeRequired(String attribute) {
    ServiceAttributeSet attributeSet = service.getAttributeSet();
    for (ServiceAttributeSetLink attributeSetLink : attributeSet.getAttributeSetLinks()) {
      if (attribute.equals(attributeSetLink.getAttribute().getName())) {
        return attributeSetLink.isRequired();
      }
    }
    return false;
  }
  */

  public List<ServiceAmountPrice> getServiceAmountPrices() {
    return serviceAmountPrices;
  }

  public ServiceAmountPrice getServiceAmountPrice() {
    return serviceAmountPrice;
  }

  void resetServiceAmountPrice() {
    serviceAmountPrice = new ServiceAmountPrice();
    if (maxAmountToPrice != 0) {
      serviceAmountPrice.setAmountFrom(maxAmountToPrice);
      serviceAmountPrice.setAmountTo(maxAmountToPrice + lastAmountPriceDelta);
    }
  }

  public void addServiceAmountPrice() {
    if (serviceAmountPrice.getAmountFrom() > serviceAmountPrice.getAmountTo()) {
      ViewUtils.showError("Количество \"от\" должно быть меньше либо равно количеству \"до\".");
      return;
    }
    if (serviceAmountPrice.getAmountTo() > maxAmountToPrice) {
      maxAmountToPrice = serviceAmountPrice.getAmountTo();
    }
    lastAmountPriceDelta = serviceAmountPrice.getAmountTo() - serviceAmountPrice.getAmountFrom();
    serviceAmountPrices.add(serviceAmountPrice);
    Collections.sort(serviceAmountPrices);
    resetServiceAmountPrice();
    ViewUtils.showMessage("Цена задана");
    RequestContext.getCurrentInstance().execute("PF('addServiceAmountPriceDialog').hide();");
  }

  public String getAttrColor() {
    return attrColor;
  }

  public Service getSubService() {
    return subService;
  }

  public void setSubService(Service subService) {
    this.subService = subService;
  }
}