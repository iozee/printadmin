package ru.iozee.easprint.view;

import org.primefaces.context.RequestContext;
import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import ru.iozee.common.criteria.ServiceCriteria;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.service.ServiceService;

import javax.faces.bean.ViewScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@Named
@ViewScoped
public class ServiceMB implements Serializable {

  private Service service;

  private Service subService;

  @Inject
  private ServiceService serviceService;

  private LazyDataModel<Service> lazyDataModel;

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
  }

  public LazyDataModel<Service> getLazyDataModel() {
    if (lazyDataModel == null && serviceService != null) {
      lazyDataModel = new LazyDataModel<Service>() {
        @Override
        public List<Service> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
          // all root services
          ServiceCriteria serviceCriteria = new ServiceCriteria(first, pageSize, sortField, sortOrder, filters);
          serviceCriteria.addParentIsNullCondition();
          List<Service> result = serviceService.getAllByCriteria(serviceCriteria);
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

  public List<Service> getAllServices() {
    return serviceService.getAllServices();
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