SELECT
  this_.id                                                                                                      AS id1_34_0_,
  this_.clientId                                                                                                AS clientId5_34_0_,
  this_.dateCreated                                                                                             AS dateCrea2_34_0_,
  this_.orderId                                                                                                 AS orderId3_34_0_,
  this_.timeCreated                                                                                             AS timeCrea4_34_0_,
  (SELECT IFNULL((SELECT SUM(oi.cost)
                  FROM order_item oi
                  WHERE oi.orderId = this_.id AND oi.deleted = 0),
                 0))                                                                                            AS formula1_0_,
  (SELECT COUNT(*)
   FROM order_item oi
   WHERE oi.orderId = this_.id AND oi.deleted =
                                   0)                                                                           AS formula2_0_,
  (SELECT IFNULL((SELECT CEILING(((SELECT                                  COUNT(*)
                                   FROM order_item
                                     INNER JOIN order_item_status STATUS ON order_item.status = status.id
                                   WHERE
                                     order_item.orderId = this_.id AND status.code IN ('COMPLETE', 'GIVEN_TO_CLIENT')
                                     AND order_item.deleted = 0) / (SELECT COUNT(*)
                                                                    FROM order_item
                                                                    WHERE order_item.orderId = this_.id AND
                                                                          order_item.deleted = 0)) * 100)),
                 0))                                                                                            AS formula3_0_
FROM orders this_