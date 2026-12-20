
/* 

This is all the code for csc 222 to learn Java.



*/


/* 
public class main {
  public static void main(String[] args) {
    System.out.println("Hello, World!");
  

     int wage; // must be declared too use 

     wage = 20;

     System.out.print("Wage is: ");  // System.out.print("Wage is: " + wage); 
     System.out.println(wage);
     System.out.println("Goodbye.");
  }
} 


*/

/*


 Operators in Java

  +  addition
  -  subtraction
  *  multiplication
  /  division
  %  modulus (remainder)

  ==  equal to 

  != not equal to




*/




/* 

Multi-branch if-else statements



if (expression1) {
   // Statements that execute when expression1 is true
   // (first branch)
}
else if (expression2) {
   // Statements that execute when expression1 is false and expression2 is true
   // (second branch)
}
else {
   // Statements that execute when expression1 is false and expression2 is false
   // (third branch)
}




*/



/*

Logical Operators 

a && b 	Logical AND (&&): true when both of its operands are true
a || b 	Logical OR (||): true when at least one of its two operands are true
!a 	Logical NOT (!): true when its one operand is false, and vice-versa.




*/

/* 

The statement i = i + 1 is so common that the language supports the shorthand ++i, with ++ known as the increment operator. (Likewise, -- is the decrement operator, --i means i = i - 1). As such, a standard way to loop N times is shown below. 




int i;
...
for (i = 0; i < N; ++i) {
   ...
}

example: 

inputVal is read from input representing the value to be output. Complete the for loop to output inputVal 7 times.

(i = 0; i < 7; ++i) 


*/




/*

 A break statement in a loop causes an immediate exit of the loop. A break statement can sometimes yield a loop that is easier to understand. 

if (mealCost == userMoney) {
            break;
         }

A continue statement in a loop causes an immediate jump to the loop condition check. A continue statement can sometimes improve the readability of a loop. 

 if (((numTacos + numEmpanadas) % numDiners) != 0) {
               continue;
            }


*/




/* 


++a increments the value of a by 1. 


int a = 2;
++a;
System.out.println(a); 

output: 3

for (a = 0; a < 4; ++a) {
    System.out.println(a);
}

output: 

0
1
2
3



*/





/*

Method Signature:

A method is a block of instructions that can be called and executed from another block of instructions. In Java all methods belong to a class. A class may have many methods and each method needs to be distinguishable from other methods. Java also supports methods with the same name defined in different classes. Remember a Java class is an independently compliable collection of code.

// The following method signatures all have the same name but are 'overloaded' because they all have different parameter type lists.
myMethod()              //No parameters
myMethod(int)           //Single 'int' parameter
myMethod(int, int)      //two 'int' parameters
myMethod(int, double)   //two parmeters - 'int' followed by 'double'
myMethod(double, int)   //two parameters - 'double' followed by 'int', Note that order matters.
*/



/*

 A parameter is a method input specified in a method definition. Ex: A pizza area method might have diameter as an input.
An argument is a value provided to a method's parameter during a method call. Ex: A pizza area method might be called as calcPizzaArea(12.0) or as calcPizzaArea(16.0). 



*/


/*

Calling methods: 

public class MethodsCallingMethods {

   public static double calcCircleArea(double circleDiameter) {
      double circleRadius;
      double circleArea;
      double piVal = 3.14159265;
           
      circleRadius = circleDiameter / 2.0;
      circleArea = piVal * circleRadius * circleRadius;
           
      return circleArea;
   }

   public static double pizzaCalories(double pizzaDiameter) {
      double totalCalories;
      double caloriesPerSquareInch = 16.7;    // Regular crust pepperoni pizza
           
      totalCalories = calcCircleArea(pizzaDiameter) * caloriesPerSquareInch;
           
      return totalCalories;
   }

   public static void main (String [] args) {
      System.out.printf("12 inch pizza has %.2f calories.\n", pizzaCalories(12.0));
      System.out.printf("14 inch pizza has %.2f calories.\n", pizzaCalories(14.0));
   }
}

public static describes a method:
- public: Other classes can access the method.
- static: You can call the method without creating an object.

After public static, write the type of value the method returns:
Type	 - Use when the method returns
int	- A whole number
double	- A decimal number
String	- Text
boolean	- true or false
void	- Nothing, such as a method that only prints


*/


/*


IPO Chart	Input - Process - Output Chart: used to identify three key elements of the problem.
1. inputs needed to obtain the desired output. 
2. Processes needed to convert the input into the desired output
3. Outputs needed to solve the problem. May include user prompts.
Algorithms and Flowcharts	Algorithms and Flowcharts are used to map the logic needed to solve the problem.
Programming Language	A programming language is needed to give instructions to a computer. This includes the ability to write, compile, and run programs. A programming language is a human readable source code that can then be converted into machine code that can be executed by the computer.
Command Line Interface	The command line or terminal provides a direct interface with the Operating System to call and run programs. 
Version Control 	Version control software is used to keep track of different versions of the same piece of software.
Test Environments	Test environments offer controlled environments to help ensure that your program behaves as intended. Programs can be broken down into smaller components and tested one piece at a time. This is referred to as "Unit Testing".
IDE	Integrated Development Environment - A set of program development tools integrated into a single piece of software. An IDE normally includes a programming language editor that includes automatic syntax checking, a compiler to convert source code into the appropriate machine code, a runtime environment to test the code, and debugging tools.
Debugging	Debugging is the process of finding and removing/correcting errors in a program. Many IDEs offer debugging tools that allow the programmer to step through a program one line at a time. Doing this permits the programmer to check the contents of variables, examine logic, and study the flow of a program. Programmers may also use output statements to follow the flow of their program.

VCS - Version Control System: A system that records changes to a file or set of files over time so that you can recall specific versions later.

Summary of Version Control Systems:
- Central VCS: All changes are stored in a single central repository.
- Distributed VCS: Each developer has a complete copy of the repository, including the full history of changes.
- Hybrid VCS: Combines elements of both central and distributed systems, allowing offline work with a local repository while maintaining a central repository for coordination.

*/





/*
Unit Testing - The process of testing individual units or components of a software application to ensure that each unit performs as expected. Unit tests are typically written by developers and are used to catch bugs early in the development process.

testbench is a program whose job is to thoroughly test another program (or portion) via a series of input/output checks known as test cases. Unit testing means to create and run a testbench for a specific item (or "unit") like a method or a class.  

Regression testing means to retest an item like a class anytime that item is changed; if previously-passed test cases fail, the item has "regressed". 




*/


public class main {
   public static void Second(String[] args) { 
      Rectangle myRectangle = new Rectangle();

      myRectangle.setSize(1, 4);
      if (myRectangle.getArea() != 4) {
         System.out.println("FAILED getArea() for 1, 4");
      }
      if (myRectangle.getPerimeter() != 10) {
         System.out.println("FAILED getPerimeter() for 1, 4");
      }

      myRectangle.setSize(2, 6);
      if (myRectangle.getArea() != 12) {
         System.out.println("FAILED getArea() for 2, 6");
      }
      if (myRectangle.getPerimeter() != 16) {
         System.out.println("FAILED getPerimeter() for 2, 6");
      }

      int bonusVal = 12;
      if (bonusVal == 12) {
         System.out.println("Bonus is 12");
      }
      else {
         System.out.println("Bonus is not 12");
      }
   }
}

class Rectangle {
   private int height;
   private int width;

   public void setSize(int heightVal, int widthVal) {
      height = heightVal;
      width = widthVal;
   }

   public int getArea() {
      return height * width;
   }

   public int getPerimeter() {
      return (height * 2) + (width * 2);
   }
}

/*

An algorithm is a sequence of steps for solving a problem

A recursive algorithm is an algorithm that breaks the problem into smaller subproblems and applies the same algorithm to solve the smaller subproblems.



binary search is a recursive algorithm that finds the position of a target value within a sorted array. The algorithm compares the target value to the middle element of the array. If they are not equal, the half in which the target cannot lie is eliminated and the search continues on the remaining half until it is successful or the remaining half is empty.

 A binary search algorithm begins at the midpoint of the range and halves the range after each guess.



Fibonacci sequence

Recursive methods can solve certain math problems, such as computing the Fibonacci sequence. The Fibonacci sequence is 0, 1, 1, 2, 3, 5, 8, 13, 21, 34, etc.; starting with 0, 1, the pattern is to compute the next number by adding the previous two numbers. 




 Greatest common divisor (GCD)

Recursion can solve the greatest common divisor problem. The greatest common divisor (GCD) is the largest number that divides evenly into two numbers, e.g. GCD(12, 8) = 4. One GCD algorithm (described by Euclid around 300 BC) subtracts the smaller number from the larger number until both numbers are equal. Ex:

    GCD(12, 8): Subtract 8 from 12, yielding 4.
    GCD(4, 8): Subtract 4 from 8, yielding 4.
    GCD(4, 4): Numbers are equal, return 4.
    
The following recursively computes the GCD of two numbers. The base case is that the two numbers are equal, so that number is returned. The recursive case subtracts the smaller number from the larger number and then calls GCD with the new pair of numbers.







*/