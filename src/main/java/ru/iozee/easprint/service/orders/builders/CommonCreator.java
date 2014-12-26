package ru.iozee.easprint.service.orders.builders;

import ru.iozee.common.dao.CommonDao;
import ru.iozee.easprint.dao.DaoHolder;
import ru.iozee.easprint.service.orders.helpers.OrderDataAggregator;
import ru.iozee.easprint.enums.ServiceEnum;

/**
 * @author izerenev
 *         Date: 07.10.2014
 */
public class CommonCreator {

  private EntityBuilder entityBuilder;

  private final OrderDataAggregator aggregator;

  private CommonDao dao;

  public CommonCreator(OrderDataAggregator aggregator, DaoHolder daoHolder) {
    this.aggregator = aggregator;
    init(aggregator, daoHolder);
  }

  private void init(OrderDataAggregator aggregator, final DaoHolder daoHolder) {

    switch (ServiceEnum.valueOf(aggregator.getService().getCode())) {

      case NOTEBOOK:
        dao = daoHolder.getOrderNotebookDao();
        entityBuilder = new NotebookBuilder();
        break;

      case BANNER:
        dao = daoHolder.getOrderBannerDao();
        entityBuilder = new BannerBuilder();
        break;

      case VISITING_CARD:
        dao = daoHolder.getOrderVisitingCardDao();
        entityBuilder = new VisitingCardBuilder();
        break;

      case BROCHURE:
        dao = daoHolder.getOrderBrochureDao();
        entityBuilder = new BrochureBuilder();
        break;

      case LEAFLET:
        dao = daoHolder.getOrderLeafletDao();
        entityBuilder = new LeafletBuilder();
        break;

      default:
        throw new IllegalArgumentException();

    }
  }

  @SuppressWarnings("unchecked")
  public void create() {
    dao.create(entityBuilder.buildEntity(aggregator));
  }
}
