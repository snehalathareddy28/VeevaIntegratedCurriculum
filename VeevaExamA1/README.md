Veeva Technical Exam | Core Java & Selenium Automation

Overview

This folder contains my hands-on work from the Veeva Technical Exam. I worked on two areas: Core Java programming and Selenium WebDriver automation.

My focus was to understand each problem, implement the required logic, execute the programs, and maintain the results with screenshots and screen recordings.

The repository is organized into two parts to keep the Java solutions and automation exercises easy to explore.

---

Part A – Core Java

This section focuses on solving programming problems using Java and applying object-oriented and collection-based concepts.

Concepts Practiced

- Classes and Objects
- Object-Oriented Programming (OOP)
- Arrays and Strings
- Collections Framework and ArrayList
- Sorting and Comparators
- Lambda Expressions
- Java 8 Features
- Logical Problem Solving

Program: Contest Leaderboard Ranking

I implemented a leaderboard that ranks contest participants based on their performance.

The program uses the following ranking rules:

1. Problems Solved: Participants with more solved problems rank higher.
2. Penalty Time: If the number of solved problems is equal, the participant with lower penalty time ranks higher.
3. Rating: If both values are equal, the participant with the higher rating ranks higher.
4. Username: If all previous criteria are equal, usernames are arranged alphabetically.

Technologies used: Java, ArrayList, Collections, Comparator and Lambda Expressions.

Execution Screenshots

Java Program – Execution 1

"Java Program 1" (Screenshots/java1.png)

Java Program – Execution 2

"Java Program 2" (Screenshots/java2.png)

---

Part B – Selenium Automation

In this section, I practiced automating browser interactions using Selenium WebDriver with Java.

I worked with browser elements, alerts, windows and forms to understand how common web application interactions can be automated.

Practical Exercises

Exercise| What I Practiced
JavaScript Alerts| Handling alerts, reading alert messages, accepting and dismissing them
Multiple Windows and Tabs| Switching between browser windows using window handles
Dynamic Form Handling| Locating elements and entering data into form fields

Concepts Practiced

- Selenium WebDriver
- Browser Launch and Handling
- Locators and WebElements
- JavaScript Alerts
- Multiple Windows and Tabs
- Dynamic Web Elements
- Form Handling
- Browser Interactions

Execution Screenshot

"Selenium Execution" (Screenshots/Selenium.png)

Practical Screen Recordings

I have also included recordings of the exercises to show how the automation works during execution.

1. JavaScript Alerts Handling

"▶ Watch Alerts Handling Demo" (Screenshots/Alerts.mp4)

2. Dynamic Form Handling

"▶ Watch Dynamic Form Demo" (Screenshots/form.mp4)

3. Multiple Windows and Tabs

"▶ Watch Window and Tab Switching Demo" (Screenshots/tabswitch.mp4)

---

Technologies & Tools

Technology| Purpose
Java 17| Programming language
IntelliJ IDEA| Development environment
Maven| Project and dependency management
Selenium WebDriver 4.52.0| Browser automation
TestNG 7.12.0| Testing framework dependency
Google Chrome| Browser for automation
Git & GitHub| Version control and code hosting

---

Project Structure

VeevaExamA1/
│
├── src/
│   └── main/
│       └── java/
│           └── org/example/
│               ├── Part_A/
│               │   └── PayrollSystem/
│               │       ├── ContestLeaderBoard/
│               │       │   └── Main.java
│               │       ├── Employee.java
│               │       ├── FullTimeEmployee.java
│               │       ├── ContractEmployee.java
│               │       ├── PayrollManager.java
│               │       └── Main.java
│               │
│               └── Part_B/
│                   ├── HandleAlerts.java
│                   ├── multipleWindowHandling.java
│                   └── DynamicFormSV.java
│
├── Screenshots/
│   ├── java1.png
│   ├── java2.png
│   ├── Selenium.png
│   ├── Alerts.mp4
│   ├── form.mp4
│   └── tabswitch.mp4
│
├── pom.xml
└── README.md

---

Running the Programs

1. Clone the repository and open the "VeevaExamA1" folder in IntelliJ IDEA.
2. Configure JDK 17.
3. Reload the Maven project and allow dependencies to download.
4. Open the required Java class.
5. Run the class using the IntelliJ Run option beside its "main()" method.
6. For Selenium exercises, ensure Google Chrome is installed.

---

Learning Outcome

Working on these exercises helped me strengthen my Java programming fundamentals and gain practical exposure to browser automation.

I got an opportunity to work with sorting logic, collections, comparators and object-oriented programming in Java. On the automation side, I practiced interacting with browser elements, handling alerts, switching windows and working with forms using Selenium WebDriver.

I have kept the source code, screenshots and execution recordings together so that my implementation and learning progress can be reviewed easily.

---

This folder represents my practical work and learning from the Veeva Technical Exam.
