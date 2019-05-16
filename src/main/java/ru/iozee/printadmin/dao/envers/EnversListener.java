package ru.iozee.printadmin.dao.envers;

import org.hibernate.envers.RevisionListener;
import ru.iozee.printadmin.security.SecurityUtils;

public class EnversListener implements RevisionListener {

    public void newRevision(Object revisionEntity) {
        EnversEntity revision = (EnversEntity) revisionEntity;
        revision.setUser(SecurityUtils.getCurrentUser());
    }

}