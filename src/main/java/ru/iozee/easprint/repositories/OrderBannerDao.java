package ru.iozee.easprint.repositories;

import org.springframework.data.repository.CrudRepository;
import ru.iozee.easprint.model.orders.OrderBanner;

public interface OrderBannerDao extends CrudRepository<OrderBanner, Integer> {
}
