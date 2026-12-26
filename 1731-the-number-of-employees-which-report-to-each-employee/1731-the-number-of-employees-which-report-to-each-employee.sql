# Write your MySQL query statement below
select reports_to as employee_id ,
(select e2.name from Employees as e2 where e2.employee_id=e1.reports_to) as name,
count(*) as reports_count, round(sum(age)/count(*)) as average_age
from Employees as e1 
where !isNull(e1.reports_to)
group by e1.reports_to order by e1.reports_to;