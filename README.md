Simple Java Calculator

This is a basic, command-line calculator program written in Java. It allows users to perform simple arithmetic operations (addition, subtraction, multiplication, and division) on two numbers.

Features

Four Basic Operations: Supports Addition (+), Subtraction (-), Multiplication (*), and Division (/).

User-Friendly: Prompts the user to enter two numbers and an operator.

Division by Zero Handling: Includes a check to prevent the program from crashing if the user attempts to divide by zero.

Continuous Calculations: Asks the user if they want to perform another calculation after each operation, allowing for repeated use without restarting the program.

How to Compile and Run

You must have a Java Development Kit (JDK) installed on your system to compile and run this program.

Save the Code:
Save the Java code into a file named calculator.java inside a folder named calculator_program.

Open Your Terminal or Command Prompt:
Navigate to the directory containing the calculator_program folder (not inside it).

Compile the Program:
Run the following command to compile the Java file. This will create a .class file.

javac calculator_program/calculator.java


Run the Program:
Execute the compiled code using the following command. Make sure to use the fully qualified name (including the package).

java calculator_program.calculator


Example Session

Enter first number: 10
Enter operator (+, -, *, /): *
Enter second number: 5
10.0 * 5.0 = 50.0
Do you want to perform another calculation? (yes/no): yes
Enter first number: 12
Enter operator (+, -, *, /): /
Enter second number: 0
Error: Cannot divide by zero.
Do you want to perform another calculation? (yes/no): no
Calculator shutting down. Goodbye!
