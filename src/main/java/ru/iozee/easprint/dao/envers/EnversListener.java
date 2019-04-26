package ru.iozee.easprint.dao.envers;

import org.hibernate.envers.RevisionListener;
import ru.iozee.common.security.SecurityUtils;

public class EnversListener implements RevisionListener {

    public void newRevision(Object revisionEntity) {
        EnversEntity revision = (EnversEntity) revisionEntity;
        revision.setUser(SecurityUtils.getCurrentUser());
    }

}