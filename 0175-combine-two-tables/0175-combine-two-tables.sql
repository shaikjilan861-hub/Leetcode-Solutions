# Write your MySQL query statement below
SELECT p.firstName,p.lastName,a.city, a.state
From Person P
Left Join Address A
on p.personId=a.personId;