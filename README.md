# Expense Tracker

A simple command-line Expense Tracker application built using Java.

## Features

* Add an expense
* Update an expense
* Delete an expense
* List all expenses
* View total expenses
* View expenses summary for a specific month
* Store expenses in a text file

## How to Run

Compile the program:

```bash
javac ExpenseTracker.java
```

Add an expense:

```bash
java ExpenseTracker add --description "Lunch" --amount 20
```

List expenses:

```bash
java ExpenseTracker list
```

View summary:

```bash
java ExpenseTracker summary
```

View monthly summary:

```bash
java ExpenseTracker summary --month 8
```

Delete an expense:

```bash
java ExpenseTracker delete --id 2
```

Update an expense:

```bash
java ExpenseTracker update --id 1 --description "Breakfast" --amount 25
```

## Project URL

https://roadmap.sh/projects/expense-tracker
