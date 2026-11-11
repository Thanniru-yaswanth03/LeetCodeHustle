// Problem: 175. Combine Two Tables
// Difficulty: Easy
// Language: JavaScript
// Performance: 50 ms (75.0%), 16.0 MB (70.0%)
// Submitted: 2026-11-11T10:05:02.554Z

# Write your MySQL query statement below
select Person.firstName, Person.lastName, Address.city ,Address.state 
FROM Person
LEFT JOIN Address
ON Person.personId = Address.personId;