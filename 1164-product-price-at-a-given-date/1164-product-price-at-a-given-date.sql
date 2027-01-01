# Write your MySQL query statement below
with temp as(
select product_id , new_price ,change_date,
rank() over(partition by product_id order by change_date desc) as rnk
from Products 
where change_date<='2019-08-16'
)

select product_id, new_price as price 
from temp where rnk=1

union all

select distinct product_id , 10 as price
from Products   
where product_id not in
(
    select  t.product_id from temp t
)
;