package ru.iozee.easprint.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.iozee.common.service.CommonServiceImpl;
import ru.iozee.easprint.dao.ClientDao;
import ru.iozee.easprint.model.Client;

import javax.transaction.Transactional;

/**
 * @author izerenev
 *         Date: 08.05.2014
 */
@Service
@Transactional
public class ClientService extends CommonServiceImpl<Client, ClientDao> {
  @Autowired
  @Override
  public void setDao(ClientDao clientDao) {
    dao = clientDao;
  }
}
