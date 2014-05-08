package ru.iozee.easprint.dao;

import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.CommonDaoImpl;
import ru.iozee.easprint.model.Machine;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Repository
public class MachineDao extends CommonDaoImpl<Machine> {
  @Override
  protected Class<Machine> getEntityClass() {
    return Machine.class;
  }
}
