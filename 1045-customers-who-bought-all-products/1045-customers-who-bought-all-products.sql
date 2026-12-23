# Write your MySQL query statement below
select c1.customer_id
from Customer c1 
inner join 
Customer c2
on c1.customer_id =c2.customer_id and c1.product_key<>c2.product_key
group by c1.customer_id 
having (
    select count(*) from Product
) = count(distinct c1.product_key);
