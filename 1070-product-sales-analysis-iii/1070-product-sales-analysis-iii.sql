-- Write your PostgreSQL query statement below
select s.product_id,s.year as first_year, s.quantity,s.price
from Sales as s
where s.year=(select t.year from Sales as t where t.product_id =s.product_id order by t.year limit 1 );