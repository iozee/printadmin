package ru.iozee.easprint.view;

import org.primefaces.model.LazyDataModel;
import org.primefaces.model.SortOrder;
import ru.iozee.common.MyBeansFactory;
import ru.iozee.common.criteria.ServiceCriteria;
import ru.iozee.common.view.PFSortOrderConverter;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.service.ServiceService;

import javax.annotation.PostConstruct;
import javax.faces.view.ViewScoped;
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

  public LazyDataModel<Service> getLazyDataModel() {
    if (lazyDataModel == null && serviceService != null) {
      lazyDataModel = new LazyDataModel<Service>() {
        @Override
        public List<Service> load(int first, int pageSize, String sortField, SortOrder sortOrder, Map<String, Object> filters) {
          // all root services
          ServiceCriteria serviceCriteria = new ServiceCriteria(first, pageSize, sortField, PFSortOrderConverter.getMySortOrder(sortOrder), filters);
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
    return serviceService.getAllByCriteria(new ServiceCriteria());
  }
}