package packages1;

import packages2.practice; // user-defined package
import java.util.*;// built-in package

import static java.lang.Math.*; 

public class main{
    public static void main(String[] args) {
        System.out.println("package1 Information");
        practice sb = new practice();
        sb.display();
        sb.show();

        // built-in package example
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("Hello, " + name + "! Welcome to package1.");

        // static import example
        double result = sqrt(16); // Using sqrt() method from Math class
        System.out.println("The square root of 16 is: " + result);

    }
}