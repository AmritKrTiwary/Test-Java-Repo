package ClassObjMetha;

// Object Oriented Programming concepts:
// Object = has properties (variables) + behaviour (methods)

// A class is compiled into bytecode (.class file)
// JVM (Java Virtual Machine) loads this bytecode and creates objects at runtime

// Defining a class named 'calculator' and establishing it's behaviour
class calculator {

    // Instance variable (property of object)
    int a;

    // Method (behavior) to add two numbers
    public int add(int n1, int n2) {

        // Local variable to store result
        int r = n1 + n2;

        // Return the result to the caller
        return r;
    }
}

// Main class
public class demo {

    public static void main(String[] args) {

        // Declaring and initializing variables
        int num1 = 4;
        int num2 = 5;

        // Creating object of calculator class
        calculator calc = new calculator();

        // Calling method using object and storing result
        int result = calc.add(num1, num2);   

        // Printing output
        System.out.println(result);
    }
}