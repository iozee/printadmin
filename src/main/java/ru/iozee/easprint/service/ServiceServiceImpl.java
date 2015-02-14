package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.common.criteria.CommonCriteria;
import ru.iozee.easprint.dao.*;
import ru.iozee.easprint.model.*;

import java.io.Serializable;
import java.util.List;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@org.springframework.stereotype.Service
@Transactional
public class ServiceServiceImpl implements ServiceService, Serializable {

  @Autowired
  private ServiceDao serviceDao;

  @Autowired
  private MaterialDao materialDao;

  @Override
  public Service getById(int id) {
    return serviceDao.getById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Service> getAll() {
    return serviceDao.getAll();
  }

  @Override
  @Transactional(readOnly = true)
  public List<Service> getAllByCriteria(CommonCriteria criteria) {
    return serviceDao.getByCriteria(criteria);
  }

  @Override
  @Transactional(readOnly = true)
  public int getObjectsCount(CommonCriteria criteria) {
    return serviceDao.getCountByCriteria(criteria);
  }

  @Override
  public Service create(Service service) {
    return serviceDao.create(service);
  }

  @Override
  public void update(Service service) {
    serviceDao.update(service);
  }

  @Override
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
  public Material getMaterialById(int id) {
    return materialDao.getById(id);
  }

  @Override
  @Transactional(readOnly = true)
  public List<Service> getAllServices() {
    return serviceDao.getAllServices();
  }
}
