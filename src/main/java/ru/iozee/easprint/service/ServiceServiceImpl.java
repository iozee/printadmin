package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import ru.iozee.easprint.dao.MaterialDao;
import ru.iozee.easprint.dao.ServiceDao;
import ru.iozee.easprint.model.Material;
import ru.iozee.easprint.model.Service;

import java.io.Serializable;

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
        return serviceDao.findById(id).orElseThrow(IllegalArgumentException::new);
    }

    public Service create(Service service) {
        return serviceDao.save(service);
    }

    public void update(Service service) {
        serviceDao.save(service);
    }

    public void delete(Service service) {
        serviceDao.delete(service);
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<Material> getAllMaterials() {
        return materialDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Iterable<Service> getAllServices() {
        return serviceDao.findAll();
    }
}
