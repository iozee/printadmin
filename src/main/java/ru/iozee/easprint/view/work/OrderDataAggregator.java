package ru.iozee.easprint.view.work;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.iozee.easprint.model.Material;
import ru.iozee.easprint.model.Service;
import ru.iozee.easprint.service.OrderService;
import ru.iozee.easprint.view.orders.Format;
import ru.iozee.easprint.view.orders.PrintWork;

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

  public enum Orientation {
    NA(), LANDSCAPE("Альбомная"), PORTRAIT("Портретная");

    private String name;


    Orientation(String name) {
      this.name = name;
    }

    Orientation() {
    }

    public String getName() {
      return name;
    }
  }

  public class PreferableMaterial {

    public PreferableMaterial(Material material, int width, int height, int waste, int itemsCount) {
      this.material = material;
      this.width = width;
      this.height = height;
      this.wastePerList = waste;
      this.itemsPerList = itemsCount;
      if (width > height) {
        itemOrientation = Orientation.LANDSCAPE;
      } else if (height > width) {
        itemOrientation = Orientation.PORTRAIT;
      } else {
        itemOrientation = Orientation.NA;
      }
      setListsToPrintCount();
      setTotalWaste();
    }

    private Material material;

    private int width;

    private int height;

    private int wastePerList;

    private int itemsPerList;

    private Orientation itemOrientation;

    private int totalWaste;

    private int listsToPrintCount;

    public Material getMaterial() {
      return material;
    }

    public Orientation getItemOrientation() {
      return itemOrientation;
    }

    public int getItemsPerList() {
      return itemsPerList;
    }

    public int getListsToPrintCount() {
      return listsToPrintCount;
    }

    private void setListsToPrintCount() {
      double lists = (double) amount / itemsPerList;
      int intLists = (int) lists;
      if (intLists != lists) {
        listsToPrintCount = intLists + 1;
        return;
      }
      listsToPrintCount = intLists;
    }

    public int getTotalWaste() {
      return totalWaste;
    }

    private void setTotalWaste() {
      int oneListItemsS = itemsPerList * width * height;
      int overallItemsS = oneListItemsS * getListsToPrintCount();
      int overallRequestedItemsS = amount * width * height;
      int notPrintedWaste = overallItemsS - overallRequestedItemsS;
      int overallWaste = wastePerList * getListsToPrintCount() + notPrintedWaste;
      int overallListsS = material.getWidth() * material.getHeight() * getListsToPrintCount();
      totalWaste = overallWaste * 100 / overallListsS;
    }
  }

  private class PreferableMaterialComparator implements Comparator<PreferableMaterial> {
    @Override
    public int compare(PreferableMaterial o1, PreferableMaterial o2) {
      if (o1.getTotalWaste() < o2.getTotalWaste()) {
        return -1;
      }
      if (o1.getTotalWaste() > o2.getTotalWaste()) {
        return 1;
      }
      //return o1.material.getPrice().compareTo(o2.material.getPrice());
      return 0;
    }
  }

  private List<PreferableMaterial> preferableMaterials;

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

  private Material materialData = new Material();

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

  public Material getMaterialData() {
    return materialData;
  }

  public void setMaterialData(Material materialData) {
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
    if (materialData != null) {
      result = result.add(BigDecimal.valueOf(materialData.getPrice()));
    }
    for (OrderDataAggregator dataAggregator : subServiceOrderData.values()) {
      if (dataAggregator.getMaterialData() != null) {
        result = result.add(BigDecimal.valueOf(dataAggregator.getMaterialData().getPrice()));
      }
    }
    return result;
  }

  public void updatePreferableMaterial() {
    if (format.getHeight() == null || format.getHeight() == 0 || format.getWidth() == null || format.getWidth() == 0) {
      return;
    }
    List<Material> materialList = orderService.getAllMaterials();
    preferableMaterials = new ArrayList<PreferableMaterial>();
    for (Material material : materialList) {
      //LOG.warn("========== " + material.getName() + ", " + material.getWidth() + "х" + material.getHeight() + " ============");
      // by item width
      getMaterialWaste(material, format.getWidth(), format.getHeight());
      // by item height
      getMaterialWaste(material, format.getHeight(), format.getWidth());
    }
    if (!preferableMaterials.isEmpty()) {
      Collections.sort(preferableMaterials, new PreferableMaterialComparator());
      preferableMaterial = preferableMaterials.iterator().next();
    }
  }

  private void getMaterialWaste(Material material, int oneSide, int otherSide) {
    //LOG.warn("*** " + oneSide + " x " + otherSide);
    int mWidth = material.getWidth();
    if (mWidth < oneSide) {
      //LOG.warn("too short");
      return;
    }
    int mHeight = material.getHeight();
    if (mHeight < otherSide) {
      //LOG.warn("too short");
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
    //LOG.warn("Items count: " + itemsCount);
    //LOG.warn("Waste: " + waste);
  }

  public PreferableMaterial getPreferableMaterial() {
    return preferableMaterial;
  }

  public List<PreferableMaterial> getPreferableMaterials() {
    return preferableMaterials;
  }
}
