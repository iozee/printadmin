package ru.iozee.easprint.dao;

import ru.iozee.common.dao.CommonDao;
import ru.iozee.common.dao.CriteriaDao;
import ru.iozee.easprint.model.Client;
import ru.iozee.easprint.service.ClientCriteria;

public interface ClientDao extends CommonDao<Client>, CriteriaDao<Client, ClientCriteria> {
}
