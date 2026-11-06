public class methods {

    
    /*  static method
    static void add(int a , int b){
        System.out.println("add of two number is "+ (a+b));
    }
        */

    //instance method
    void sub(int a, int b){
        System.out.println("sub of two numbers"+ (a-b));
    }

    int value1 = 10; // instance field both
    int value2 = 25;

    // static method using their instance fields

    static void mul(methods a, methods b){
       // System.out.println("multiply of two "+(value1+ value2));// error because it was acess the instance field in static
       System.out.println("values "+(a.value1*b.value2));
    }

    //parameters

    static int mod(int a, int b){
        return a%b;
    }

    // a and b are parameters and 5 and 2 are arguments





    //method overloading

    //task 1 :calculator method overloading with add oprartions

    void add(int a , int b){ // 2 interger parameters
        System.out.println("add of two numbers is "+ (a+b));
        
    }
    void add(int a , int b, int c){ // 3 integer parameters
        System.out.println("add of three numbers is "+ (a+b+c));
    }
    void add(double a , double b){ // 2 double parameters
        System.out.println("add of two numbers is "+ (a+b));
    }
    void add(int a , double b){ // 1 integer and 1 double parameters
        System.out.println("add of two numbers is "+ (a+b));
    }


    // task 2 : primitive widening 

    static void show(int x) {
        System.out.println("int");
    }

    static void show(long x) {
        System.out.println("long");
    }

    static void show(double x) {
        System.out.println("double");
    }


    // task 3 : method boxinng vs primitive widening

     static void test(long x) {
        System.out.println("long");
    }

    static void test(Integer x) {
        System.out.println("Integer");
    }

    static void test(Number x) {
        System.out.println("Number");

    }

    // important :

    // null :

    // null can be passed to any reference type, but not to primitive types
    // Create overloaded methods: show(String), show(Integer), show(Object).
    // Call show(null) and check whether Java gives a compilation error.
    

    //variable arguments (varargs) : it is used to pass variable number of arguments to a method

    //Create overloaded methods: show(int), show(int, int), show(int... values).
    // Call show(10), show(10, 20), show(10, 20, 30), and show().
    
    public static void main(String[] args) {
       // add(5,6);// call it, static method

        methods s = new methods();// obj creation 
        s.sub(7,8);

        methods.mul(s, s);

        methods m = new methods();

        m.add(5,2);
        m.add(3,45,53);
        m.add(3.5, 4.5);
        m.add(3, 4.5);

        System.out.println("  ");

        byte b = 5;
        short s1 = 5;
        char c = 'a';

        show(b); // primitive widening byte to int
        show(s1); // primitive widening short to int
        show(c); // primitive widening char to int

        System.out.println("  ");

        test(5); // primitive widening int to long
        test(new Integer(5)); // boxing int to Integer
        // becase of boxing and primitive widening, primitive widening is preferred over boxing

    }
}
