
# 📅 Calendar & Leap-Year Utility

A Java-based calendar application that validates dates and provides useful calendar information.

## 📌 Problem Statement

Given a date, validate it (reject impossible dates), then report:
- The day of the week
- The day number in the year
- How many days remain in the year
- Whether the year is a leap year

## 🎯 Objectives

- Validate user-entered dates.
- Identify leap years accurately.
- Calculate the day number within a year.
- Calculate the remaining days.
- Find the weekday for a given date.

## 🛠️ Technologies Used

- Java
- Visual Studio Code
- Git
- GitHub

## 📚 Concepts Used

| Concept | Application |
|---|---|
| Classes and Objects | CalendarUtility class |
| Methods | Separate calculation methods |
| Arrays | Stores days in each month |
| If-Else | Leap-year and date validation |
| Loops | Day-number calculation |
| Operators | Date and leap-year calculations |

## 📂 Project Structure

```text
CalendarLeapYearUtility/
│
├── Main.java
├── CalendarUtility.java
├── README.md
├── .gitignore
└── report/
```

## ▶️ How to Run

### Step 1: Compile

```bash
javac -d output src/*.java
```

### Step 2: Execute

```bash
java -cp output Main
```

## 🧪 Sample Test Cases

### Test Case 1: Normal Date

Input:
```text
7
12
2026
```

Expected output:
```text
Valid Date: Yes
Leap Year: No
Day Number: 341
Days Remaining: 24
Day of Week: MONDAY
```

### Test Case 2: Leap Year

Input:
```text
29
2
2024
```

Expected output:
```text
Valid Date: Yes
Leap Year: Yes
Day Number: 60
Days Remaining: 306
Day of Week: THURSDAY
```

### Test Case 3: Invalid Date

Input:
```text
29
2
2025
```

Expected output:
```text
Invalid Date!
```

## 🏁 Conclusion

This project demonstrates fundamental Java programming concepts through a practical calendar utility application. It provides experience in classes, objects, methods, arrays, loops, conditional statements and date calculations.
