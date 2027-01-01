# Write your MySQL query statement below

select distinct p2.product_id,
coalesce(
    (select p1.new_price
    from Products p1 
    where p1.change_date<='2019-08-16' and p2.product_id=p1.product_id
    order by p1.change_date desc limit 1
),10) as price
from Products p2;