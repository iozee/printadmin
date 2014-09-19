package ru.iozee.easprint.view.work;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.easprint.model.Material;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.service.OrderService;

import java.math.BigDecimal;
import java.util.*;

/**
 * @author izerenev
 *         Date: 17.09.2014
 */
public class OrderDataAggregator {

  private static final Logger LOG = LoggerFactory.getLogger(OrderDataAggregator.class);

  private OrderService orderService;

  private BigDecimal cost = BigDecimal.ZERO;

  private PreferableMaterial preferableMaterial;

  public class PreferableMaterial implements Comparable<PreferableMaterial> {

    public PreferableMaterial(Material material, int width, int height, int waste, int itemsCount) {
      this.material = material;
      this.width = width;
      this.height = height;
      this.waste = waste;
      this.itemsCount = itemsCount;
    }

    private Material material;

    private int width;

    private int height;

    private int waste;

    private int itemsCount;

    public Material getMaterial() {
      return material;
    }

    public int getWidth() {
      return width;
    }

    public int getHeight() {
      return height;
    }

    public int getWaste() {
      return waste;
    }

    public int getItemsCount() {
      return itemsCount;
    }

    @Override
    public int compareTo(PreferableMaterial o) {
      if (waste < o.waste) {
        return -1;
      }
      if (waste > o.waste) {
        return 1;
      }
      return 0;
    }
  }

  private Set<PreferableMaterial> preferableMaterials;

  public OrderDataAggregator() {
  }

  public OrderDataAggregator(Service service, OrderService orderService) {
    this.service = service;
    this.orderService = orderService;
    Set<Service> subServicesSet = service.getSubServices();
    subServiceOrderData = new HashMap<Service, OrderDataAggregator>(subServicesSet.size());
    for (Service subService : subServicesSet) {
      OrderDataAggregator orderDataAggregator = new OrderDataAggregator();
      subServiceOrderData.put(subService, orderDataAggregator);
    }
  }

  private Service service;

  private Map<Service, OrderDataAggregator> subServiceOrderData;

  private int amount = 50;

  // work types
  private PrintWork printWork = new PrintWork();

  // attributes
  private Format format = new Format();

  private MaterialData materialData = new MaterialData();

  public Service getService() {
    return service;
  }

  public void setService(Service service) {
    this.service = service;
  }

  public PrintWork getPrintWork() {
    return printWork;
  }

  public Format getFormat() {
    return format;
  }

  public MaterialData getMaterialData() {
    return materialData;
  }

  public void setMaterialData(MaterialData materialData) {
    this.materialData = materialData;
  }

  public int getAmount() {
    return amount;
  }

  public void setAmount(int amount) {
    this.amount = amount;
  }

  public Map<Service, OrderDataAggregator> getSubServiceOrderData() {
    return subServiceOrderData;
  }

  public void setSubServiceOrderData(Map<Service, OrderDataAggregator> subServiceOrderData) {
    this.subServiceOrderData = subServiceOrderData;
  }

  public BigDecimal getCost() {
    return cost;
  }

  public void countOrderCost() {
    cost = getOnePiecePrice().multiply(BigDecimal.valueOf(amount));
  }

  private BigDecimal getOnePiecePrice() {
    BigDecimal result = BigDecimal.ZERO;
    if (materialData.getMaterial() != null) {
      result = result.add(BigDecimal.valueOf(materialData.getMaterial().getPrice()));
    }
    for (OrderDataAggregator dataAggregator : subServiceOrderData.values()) {
      if (dataAggregator.getMaterialData().getMaterial() != null) {
        result = result.add(BigDecimal.valueOf(dataAggregator.getMaterialData().getMaterial().getPrice()));
      }
    }
    return result;
  }

  public void updatePreferableMaterial() {
    if (format.getHeight() == null || format.getHeight() == 0 || format.getWidth() == null || format.getWidth() == 0) {
      ViewUtils.showError("Укажите формат изделия");
      return;
    }
    List<Material> materialList = orderService.getAllMaterials();
    preferableMaterials = new TreeSet<PreferableMaterial>();
    for (Material material : materialList) {
      LOG.warn("========== " + material.getName() + ", " + material.getWidth() + "х" + material.getHeight() + " ============");
      // by item width
      getMaterialWaste(material, format.getWidth(), format.getHeight());
      // by item height
      getMaterialWaste(material, format.getHeight(), format.getWidth());
    }
    if (!preferableMaterials.isEmpty()) {
      preferableMaterial = preferableMaterials.iterator().next();
    }
  }

  private void getMaterialWaste(Material material, int oneSide, int otherSide) {
    LOG.warn("*** " + oneSide + " x " + otherSide);
    int mWidth = material.getWidth();
    if (mWidth < oneSide) {
      LOG.warn("too short");
      return;
    }
    int mHeight = material.getHeight();
    if (mHeight < otherSide) {
      LOG.warn("too short");
      return;
    }

    int wWaste = mWidth % oneSide;
    int hWaste = mHeight % otherSide;

    int wItemsCount = mWidth / oneSide;
    int hItemsCount = mHeight / otherSide;
    int itemsCount = wItemsCount * hItemsCount;

    int waste = (wWaste * otherSide * hItemsCount) +
        (hWaste * oneSide * wItemsCount) +
        (wWaste * hWaste);

    preferableMaterials.add(new PreferableMaterial(material, oneSide, otherSide, waste, itemsCount));
    LOG.warn("Items count: " + itemsCount);
    LOG.warn("Waste: " + waste);
  }

  public PreferableMaterial getPreferableMaterial() {
    return preferableMaterial;
  }
}
