package ru.iozee.easprint.service;

import org.springframework.security.access.prepost.PreAuthorize;
import ru.iozee.common.security.SPELSecurityExpressions;
import ru.iozee.common.service.LazyViewService;
import ru.iozee.easprint.model.Material;
import ru.iozee.easprint.model.Service;

import java.util.List;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@PreAuthorize(SPELSecurityExpressions.IS_AUTHENTICATED)
public interface ServiceService extends LazyViewService<Service> {

  List<Material> getAllMaterials();

  List<Service> getAllServices();

  Service getById(int id);

}
