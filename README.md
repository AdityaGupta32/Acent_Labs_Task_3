# Campus Club Manager (Java)

A console program that models college club members with different roles, using object-oriented programming.

## Features

* Abstract `Member` base class with `President`, `Treasurer` and `Volunteer` subclasses.
* Each role has its own responsibility and permissions (inheritance and polymorphism).
* Member names are private and read through a getter (encapsulation).
* Prints a summary table of all members.

## Prerequisites

* Java Development Kit (JDK) 11 or higher installed on your system.

## How to Run

1. Clone the repository:

```
git clone https://github.com/<your-username>/AscentLabs_Java_Task3.git
cd AscentLabs_Java_Task3
```

2. Compile the Java program:

```
javac ClubManager.java
```

3. Run the program:

```
java ClubManager
```

## Example Output

```
Name     Role       Responsibility       Approve  Money
Aisha    President  Leads the club       Yes      No
Rohan    Treasurer  Manages the budget   No       Yes
Meera    Volunteer  Helps run events     No       No
Kabir    Volunteer  Helps run events     No       No
```
