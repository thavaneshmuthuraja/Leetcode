# Write your MySQL query statement below
select a.product_id ,coalesce(p.new_price,10) as price from 
(select distinct product_id from Products) a
left join 
(
    select product_id,max(change_date) as change_date from Products
    where change_date<='2019-08-16'
    group by product_id
) as  b on a.product_id=b.product_id
left join
Products p 
on p.product_id=a.product_id and b.change_date=p.change_date ;