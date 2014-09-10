package ru.iozee.easprint.view;

import org.primefaces.context.RequestContext;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import org.primefaces.model.TreeNode;
import org.springframework.stereotype.Component;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.common.view.DataGridSortWrapper;
import ru.iozee.easprint.model.*;
import ru.iozee.easprint.service.ServiceService;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.faces.bean.ManagedBean;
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
@Component
public class ServiceMB {

  private Service service;

  @Resource
  private ServiceService serviceService;

  private LazyDataModel<Service> lazyDataModel;

  private ServiceUnit serviceUnit;

  private ServiceAmountPrice serviceAmountPrice;

  private List<ServiceAmountPrice> serviceAmountPrices = new ArrayList<ServiceAmountPrice>();

  private ServiceAttributeSet serviceAttributeSet;

  private TreeNode serviceAttributeTree;

  @PostConstruct
  public void init() {
    initTree();
  }

  private void initTree() {
    serviceAttributeTree = new DefaultTreeNode("Root", null);
    for (ServiceAttributeSet set : getAllServiceAttributeSets()) {
      TreeNode node = new DefaultTreeNode(set.getName(), serviceAttributeTree);
      node.setExpanded(true);
      for (ServiceAttributeSetLink link : set.getAttributeSetLinks()) {
        new DefaultTreeNode(link.getAttribute().getTitle(), node).setExpanded(true);
      }
    }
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
    RequestContext.getCurrentInstance().update(":addServiceForm:addServiceDialog");
    serviceAmountPrices.clear();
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
    RequestContext.getCurrentInstance().execute("formEdited = false;");
  }

  public void createService() {
    if (service == null) {
      ViewUtils.showMessage("Произошла ошибка");
      return;
    }
    // if service is not a "one time service", we need the prices
    if (!service.getUnit().getCode().equals("oneTime") && serviceAmountPrices.isEmpty()) {
      String unit = "";
      if (service.getUnit().getCode().equals("piece")) {
        unit = " за шт. (тираж)";
      } else if (service.getUnit().getCode().equals("squareMeter")) {
        unit = " за кв.м.";
      }
      ViewUtils.showMessage("Пожалуйста, укажите диапазоны цен" + unit);
    }
    serviceService.createServiceWithPrices(service, serviceAmountPrices);
    resetService();
    RequestContext.getCurrentInstance().execute("PF('addServiceDialog').hide(); formEdited = false;");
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

  public ServiceUnit getServiceUnitByCode(String submittedValue) {
    return serviceService.getServiceUnitByCode(submittedValue);
  }

  public ServiceAttributeColor getColorByName(String name) {
    return serviceService.getColorByName(name);
  }

  public ServiceAttributeFormat getFormatByCode(String code) {
    return serviceService.getFormatByCode(code);
  }

  public ServiceAttributeDensity getDensityByValue(String value) {
    return serviceService.getDensityByValue(value);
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

  public List<ServiceAttributeSet> getAllServiceAttributeSets() {
    return serviceService.getAllServiceAttributeSets();
  }

  public List<ServiceAttributeMaterial> getAllMaterials() {
    return serviceService.getAllMaterials();
  }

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

  public ServiceAttributeMaterial getMaterialByCode(String code) {
    return serviceService.getMaterialByCode(code);
  }

  public List<ServiceAmountPrice> getServiceAmountPrices() {
    return serviceAmountPrices;
  }

  public ServiceAmountPrice getServiceAmountPrice() {
    return serviceAmountPrice;
  }

  public void resetServiceAmountPrice() {
    serviceAmountPrice = new ServiceAmountPrice();
  }

  public void addServiceAmountPrice() {
    serviceAmountPrices.add(serviceAmountPrice);
    Collections.sort(serviceAmountPrices);
    resetServiceAmountPrice();
    ViewUtils.showMessage("Цена задана");
    RequestContext.getCurrentInstance().execute("PF('addServiceAmountPriceDialog').hide();");
  }

  public ServiceAttributeSet getAttributeSetByName(String submittedValue) {
    return serviceService.getAttributeSetByName(submittedValue);
  }

  public ServiceAttributeSet getServiceAttributeSet() {
    return serviceAttributeSet;
  }

  public void setServiceAttributeSet(ServiceAttributeSet serviceAttributeSet) {
    this.serviceAttributeSet = serviceAttributeSet;
  }

  public TreeNode getServiceAttributeTree() {
    return serviceAttributeTree;
  }
}