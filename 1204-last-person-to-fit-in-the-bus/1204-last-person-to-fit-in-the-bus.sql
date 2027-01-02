# Write your MySQL query statement below
with running_weight as (
    select *, sum(weight) over(order by turn) as running_weight
    from Queue Q
    order by weight
)
select person_name
from running_weight
where running_weight<=1000
order by running_weight desc
limit 1