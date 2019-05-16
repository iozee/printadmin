package ru.iozee.printadmin.dao;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.printadmin.model.orders.OrderBanner;

public interface OrderBannerDao extends CrudRepository<OrderBanner, Integer> {
}
