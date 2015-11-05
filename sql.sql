SELECT
  client0_.id                           AS id1_14_,
  client0_.name                         AS name2_14_,
  client0_.email                        AS email3_14_,
  client0_.mobileFirst                  AS mobileFi4_14_,
  client0_.mobileSecond                 AS mobileSe5_14_,
  client0_.phoneFirst                   AS phoneFir6_14_,
  client0_.phoneSecond                  AS phoneSec7_14_,
  (SELECT COUNT(*)
   FROM orders
   WHERE orders.clientId = client0_.id) AS formula4_
FROM client client0_