# Write your MySQL query statement below
Select p.firstName,p.lastName,a.city,a.state from Address as a right join person as p on a.personId=p.personId;