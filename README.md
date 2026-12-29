# Employee Management System (Java)

A console program that processes employee records with Java’s `Function` interface and Streams API.

## Features

- Stores a sample dataset of 10 fictional employees in an `ArrayList`
- Builds “Name — Department” strings with `Function<Employee, String>` and `map()`
- Calculates the average salary
- Filters employees older than 30 and averages their salaries
- Reports minimum, maximum, total and average salary with `DoubleSummaryStatistics`
- Groups employees by department and finds each department’s top earner
- Chains functions with `andThen()`
- Sorts employees by salary, highest first

## Requirements

JDK 8 or later.

## Run

```bash
javac -encoding UTF-8 EmployeeManagementSystem.java
java EmployeeManagementSystem
```

If symbols such as `—` or `ü` look wrong in your terminal, switch it to UTF-8.

## Sample output

```text
Average Salary (all employees): $84,600.00
Count: 7 out of 10 total employees
Average Salary (age > 30): $96,000.00
```

## Author

Innocent Kileo ([@SWE-Kileo](https://github.com/SWE-Kileo))
