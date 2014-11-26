package ru.iozee.easprint.dao;

import org.springframework.stereotype.Repository;
import ru.iozee.common.dao.AbstractUserDaoImpl;
import ru.iozee.easprint.model.PrintUser;

/**
 * Class for managing with PrintAdmin user instances in the database.
 *
 * @author izerenev
 *         Date: 26.02.14
 */
@Repository
public class PrintUserDaoImpl extends AbstractUserDaoImpl<PrintUser> {
}
