package ru.iozee.easprint.view;

import org.primefaces.event.NodeSelectEvent;
import org.primefaces.model.DefaultTreeNode;
import org.primefaces.model.TreeNode;
import ru.iozee.common.utils.ViewUtils;
import ru.iozee.easprint.model.OrderStatus;
import ru.iozee.easprint.service.OrderService;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ManagedProperty;
import javax.faces.bean.ViewScoped;
import java.util.Set;

/**
 * @author izerenev
 *         Date: 20.11.2014
 */
@ManagedBean
@ViewScoped
public class OrderWorflowMB {

  @ManagedProperty(value = "#{orderService}")
  private OrderService orderService;

  private TreeNode root;

  private TreeNode selectedNode;

  public OrderService getOrderService() {
    return orderService;
  }

  public void setOrderService(OrderService orderService) {
    this.orderService = orderService;
  }

  /*
  @PostConstruct
  public void init() {

    OrderStatus newStatus = orderService.getStatusByCode(OrderStatusEnum.NEW.getCode());
    root = new DefaultTreeNode(newStatus.getName(), null);
    root.setExpanded(true);
    root.setRowKey(newStatus.getCode());
    populate(root, newStatus);

  }
*/

  private void populate(TreeNode parent, OrderStatus status) {
    Set<OrderStatus> nextStatuses = status.getNextStatuses();
    for (OrderStatus nextStatus : nextStatuses) {
      TreeNode node = new DefaultTreeNode(nextStatus.getName(), parent);
      node.setExpanded(true);
      node.setRowKey(nextStatus.getCode());
      populate(node, nextStatus);
    }
  }

  public TreeNode getRoot() {
    return root;
  }

  public TreeNode getSelectedNode() {
    return selectedNode;
  }

  public void setSelectedNode(TreeNode selectedNode) {
    this.selectedNode = selectedNode;
  }

  public void onNodeSelect(NodeSelectEvent event) {
    TreeNode node = event.getTreeNode();
    ViewUtils.showMessage(orderService.getStatusByCode(node.getRowKey().replace("_0", "")).getName());
  }
}
