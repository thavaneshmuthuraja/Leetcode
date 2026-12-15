
select  s.product_id ,temp.year as first_year ,s.quantity,s.price
from Sales as s inner join
(
    select product_id ,min(year) as year from Sales group by product_id
) as temp on s.product_id=temp.product_id and s.year=temp.year 