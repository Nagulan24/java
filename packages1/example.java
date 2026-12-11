package packages1;
// 1. TOP-LEVEL CLASS: Only 'public' or default allowed
public class example {

    // 2. FIELDS (Variables): All 4 allowed

    private int secretCode = 101; // private field, accessible only within this class
    String packageNote = "Same package only";
    protected String familyName = "Java";
    public String appName = "StudentApp";

    // 3. CONSTRUCTORS: All 4 allowed

    public example() { }
    private example(int code) { this.secretCode = code; }
    example(String note) { this.packageNote = note; }
    protected example(String note, String name) { this.packageNote = note; this.familyName = name; }

    // 4. METHODS: All 4 allowed

    private void helperLogic() { }
    void packageTask() { }
    protected void subclassHook() { }

    public void run() {
        // 5. LOCAL VARIABLE: NO access modifiers allowed here

        int tempCount = 5; 
        System.out.println(tempCount);
    }


     // 6. NESTED CLASS: All 4 allowed
     
    private static class InternalNode {
        int value;
    }

    public static void main(String[] args) {
        
        example ex = new example();
        ex.run();
        System.out.println("Secret Code: " + ex.secretCode);
        System.out.println("Package Note: " + ex.packageNote);
        System.out.println("Family Name: " + ex.familyName);
        System.out.println("App Name: " + ex.appName);

    
   
    }
}

 class example1 //access modifier is default, so it can be accessed only within the package.
                {
    void display() {
        System.out.println("This is a private class example.");
        
    }

    private class Innerexample {
    
        String message;
        public Innerexample(String message) {
            this.message = message;
        }
    }
}


