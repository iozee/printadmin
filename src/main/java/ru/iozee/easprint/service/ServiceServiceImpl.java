package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.criteria.hibernate.CommonHibernateCriteria;
import ru.iozee.easprint.dao.MaterialDao;
import ru.iozee.easprint.dao.ServiceDao;
import ru.iozee.easprint.model.Material;
import ru.iozee.easprint.model.Service;

import java.io.Serializable;
import java.util.List;

@org.springframework.stereotype.Service
@Transactional
public class ServiceServiceImpl implements ServiceService, Serializable {

  @Autowired
  private ServiceDao serviceDao;

  @Autowired
  private MaterialDao materialDao;

  @Override
  @Transactional(readOnly = true)
  public Service getById(int id) {
    return serviceDao.getById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Service> getAllByCriteria(CommonHibernateCriteria criteria) {
    return serviceDao.getByCriteria(criteria);
  }

  @Override
  @Transactional(readOnly = true)
  public int getObjectsCount(CommonHibernateCriteria criteria) {
    return serviceDao.getCountByCriteria(criteria);
  }

  public Service create(Service service) {
    return serviceDao.create(service);
  }

  public void update(Service service) {
    serviceDao.update(service);
  }

  public void delete(Service service) {
    serviceDao.delete(service);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Material> getAllMaterials() {
    return materialDao.getAll();
  }

  @Override
  @Transactional(readOnly = true)
  public List<Service> getAllServices() {
    return serviceDao.getAll();
  }
}
