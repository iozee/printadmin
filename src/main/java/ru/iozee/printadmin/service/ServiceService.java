package ru.iozee.printadmin.service;

import org.springframework.security.access.prepost.PreAuthorize;
import ru.iozee.printadmin.security.SPELSecurityExpressions;
import ru.iozee.printadmin.model.Material;
import ru.iozee.printadmin.model.Service;

@PreAuthorize(SPELSecurityExpressions.IS_AUTHENTICATED)
public interface ServiceService {

    Iterable<Material> getAllMaterials();

    Iterable<Service> getAllServices();

    Service getById(int id);

}
