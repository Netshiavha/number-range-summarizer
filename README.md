NUMBER RANGE SUMMARIZER

This project is my solution for the Impact.com Java Take-Home Test.

The program takes a list of comma-separated numbers and groups any sequential numbers into a range.

Example:
Input: 1,3,6,7,8,12,13,14,15,21,22,23,24,31
Output: 1, 3, 6-8, 12-15, 21-24, 31

It implements the provided NumberRangeSummarizer interface and includes valid JUnit unit tests.
The project is written in Java 25 (LTS) and uses Object-Oriented principles with clean, readable code.

Project structure:

numberrangesummarizer/ (contains Main.java, NumberRangeSummarizer.java, NumberRangeSummarizerImpl.java)

test/ (contains NumberRangeSummarizerImplTest.java)

libs/ (contains junit-4.13.2.jar and hamcrest-core-1.3.jar)

How to run:

Open terminal in project root

Compile the main program:
javac numberrangesummarizer*.java

Run the program:
java numberrangesummarizer.Main

Expected output:
Input: 1,3,6,7,8,12,13,14,15,21,22,23,24,31
Result: 1, 3, 6-8, 12-15, 21-24, 31

How to run unit tests:
javac -cp ".;libs/junit-4.13.2.jar;libs/hamcrest-core-1.3.jar" numberrangesummarizer*.java test*.java
java -cp ".;libs/junit-4.13.2.jar;libs/hamcrest-core-1.3.jar" org.junit.runner.JUnitCore test.NumberRangeSummarizerImplTest

Expected result:
JUnit version 4.13.2
....
OK (4 tests)

Author:
Ntshavheni Frank Netshiavha
