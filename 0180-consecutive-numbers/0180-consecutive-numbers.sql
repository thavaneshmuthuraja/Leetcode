# Write your MySQL query statement below
select distinct a.num as ConsecutiveNums
from Logs as a join
Logs as b join Logs as c 

where a.id+1=b.id and b.id+1=c.id and a.num=b.num and b.num=c.num; 
 