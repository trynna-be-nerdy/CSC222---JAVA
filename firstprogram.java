public class firstprogram {
  public static void main(String[] args) {
    System.out.println("Hello, World!");
    int num1 = 12;
    int num2 = 5;
    int sum = num1 + num2;       
    System.out.println("The sum of " + num1 + " and " + num2 + " is: " + sum);
    
    

  }
}


/* 
Difference between all the main method declarations: 

 
Declaration	When to use
public static void	- A shared action anyone can call
private static void	- An internal helper method that doesn't need an object
public void	- An action that modifies an object's state, such as a setter
private void	- An internal action involving an object's state
public int	- A getter that returns an object's integer value
private int	- An internal calculation involving an object
public static int	- A shared calculation, such as a math function
private static int - An internal shared calculation




*/