INSERT INTO supplier(id,name) VALUES (1,'Поставщик 1'),(2,'Поставщик 2'),(3,'Поставщик 3') ON CONFLICT DO NOTHING;
INSERT INTO product(id,type,name) VALUES (1,'APPLE','Гренни Смит'),(2,'APPLE','Апорт'),(3,'PEAR','Китайская'),(4,'PEAR','Бергамот') ON CONFLICT DO NOTHING;
INSERT INTO supplier_price(supplier_id,product_id,valid_from,valid_to,price_per_kg)
SELECT v.s, v.p, DATE '2026-12-01', DATE '2026-12-31', v.price
FROM (VALUES (1,1,80),(1,2,110),(1,3,150),(1,4,170),(2,1,85),(2,2,105),(2,3,145),(2,4,180),
             (3,1,78),(3,2,115),(3,3,155),(3,4,165)) AS v(s,p,price)
WHERE NOT EXISTS (SELECT 1 FROM supplier_price x WHERE x.supplier_id=v.s AND x.product_id=v.p);
