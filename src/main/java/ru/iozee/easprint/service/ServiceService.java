package ru.iozee.easprint.service;

import org.springframework.security.access.prepost.PreAuthorize;
import ru.iozee.common.security.SPELSecurityExpressions;
import ru.iozee.common.service.CrudService;
import ru.iozee.common.service.LazyViewService;
import ru.iozee.easprint.model.*;

import java.util.List;

/**
 * @author izerenev
 *         Date: 02.06.2014
 */
@PreAuthorize(SPELSecurityExpressions.IS_AUTHENTICATED)
public interface ServiceService extends CrudService<Service>, LazyViewService<Service> {

  List<Material> getAllMaterials();

  Material getMaterialById(int id);

  List<Service> getAllServices();

}
