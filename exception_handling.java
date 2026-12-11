 class UnderAgeException extends Exception {
    public UnderAgeException(String message) {
        super(message);
    }
}
public class exception_handling {
    public static void main(String[] args) {


        try {
            int a = 30, b = 0;
            int c = a / b; // This will throw ArithmeticException
            System.out.println("Result: " + c);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } finally {
            System.out.println("Execution completed.\n");
        }


        // multiple catch blocks example

        try{
            int arr[] = new int[5];
            arr[10] = 50; // This will throw ArrayIndexOutOfBoundsException

            int res = 10 / 0; // This will throw ArithmeticException
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index is out of bounds.");
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } catch (Exception e) {
            System.out.println("Error: An unexpected error occurred.");
        }
         finally {
            System.out.println("Execution completed.");
        }

        // return statement in try-catch-finally example

        System.out.println("\nReturn statement in try-catch-finally example:\n");
        
        try {
            System.out.println("Inside try block.");
            //return; // This will exit the method, but finally block will still execute
        } catch (Exception e) {
            System.out.println("Inside catch block.");
            
        } finally {
            System.out.println("Inside finally block. This will always execute.");
        }

        // return can be used in catch block and finally block as well, but finally block will always execute before the method returns.

        // throw example

        try{
            int bal =5000;
            int withdraw =10000;

            if(withdraw> bal){
                throw new Exception("Insufficient balance.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // throws example

        divide(10, 2); // This will work fine
        try {
            divide(10, 0); // This will throw ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Custom exception example

        try {
            int age = 15;
            if (age < 18) {
                throw new UnderAgeException("You must be at least 18 years old.");
            }
        } catch (UnderAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    //throws example
    public static void divide(int a, int b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        System.out.println("Result: " + (a / b));
    }
}
/*
Practice	                    Why it matters
Catch specific exceptions                : 	Clearer handling
Never swallow exceptions                 :	Prevent hidden failures
Preserve original causes                 :	Easier debugging
Avoid exceptions for normal flow         :	Cleaner logic
Catch only when you can act	             : Better architecture
Use try-with-resources	                 : Reliable cleanup
Protect sensitive information	         : Better security
Validate inputs early	                 : Protect application state
Log useful context	                     : Easier production debugging */

// Practicing GitHub commit workflow
