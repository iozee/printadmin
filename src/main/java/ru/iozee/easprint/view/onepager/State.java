package ru.iozee.easprint.view.onepager;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.io.Serializable;

@ManagedBean
@ViewScoped
public class State implements Serializable {

    private enum Page {
        ORDERS
    }

    @PostConstruct
    private void init() {
        page = "orders";
    }

    private String page;

    public String getPage() {
        return page;
    }

    public void setPage(String page) {
        this.page = page;
    }
}
