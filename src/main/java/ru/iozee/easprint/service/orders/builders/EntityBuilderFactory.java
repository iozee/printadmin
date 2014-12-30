package ru.iozee.easprint.service.orders.builders;

import ru.iozee.common.model.CommonEntity;
import ru.iozee.easprint.enums.ServiceEnum;

/**
 * @author izerenev
 *         Date: 30.12.2014
 */
public final class EntityBuilderFactory {

  private EntityBuilderFactory() {
  }

  public static EntityBuilder<? extends CommonEntity> getBuilderByService(ServiceEnum service) {
    switch (service) {
      case NOTEBOOK:
        return new NotebookBuilder();
      case BANNER:
        return new BannerBuilder();
      case VISITING_CARD:
        return new VisitingCardBuilder();
      case BROCHURE:
        return new BrochureBuilder();
      case LEAFLET:
        return new LeafletBuilder();
    }
    throw new IllegalArgumentException();
  }

}
