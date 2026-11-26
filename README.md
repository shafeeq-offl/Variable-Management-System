
# Problem Statement

* Design a console-based application that manages variables and their values in memory, supporting both basic CRUD operations and nested transactions.

# Part 1: Basic Variable Commands

* SET <variable> <value>. Assigns the specified value to the variable, overwriting it if it already exists.
* GET <variable>. Prints the current value of the variable, or prints null / None if it is not set.
* UNSET <variable>. Deletes the variable and removes its value.
* NUMEQUALTO <value> (or COUNT <value>). Prints the total number of variables currently holding the given value.
* END. Terminates the program.

## Part 2: Transaction Commands (Nested)

* BEGIN. Opens a new transaction block. Transactions can be nested inside other transactions.
* ROLLBACK. Undoes all SET and UNSET operations performed in the most recent open transaction and closes it. Prints NO TRANSACTION if no transaction is active.
* COMMIT. Permanently applies all changes across all open transactions to the main store and closes them. Prints NO TRANSACTION if no transaction is active.
