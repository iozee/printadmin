package ru.iozee.easprint.service;

import org.springframework.security.access.prepost.PreAuthorize;
import ru.iozee.common.security.SPELSecurityExpressions;
import ru.iozee.easprint.model.Material;
import ru.iozee.easprint.model.Service;

import java.util.List;

@PreAuthorize(SPELSecurityExpressions.IS_AUTHENTICATED)
public interface ServiceService {

  Iterable<Material> getAllMaterials();

  Iterable<Service> getAllServices();

  Service getById(int id);

}
