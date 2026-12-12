class Box<T> {
    private T content;

    public void setContent(T content) {
        this.content = content;
    }

    public T getContent() {
        return content;
    }
}

class pair<K,V>
{
    private K key;
    private V value;
    

    public pair(K key, V value) {
        this.key = key;
        this.value = value;
       
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }
}

class sample{

    // genrics method

    public <T> void display(T data) {
        System.out.println("Data: " + data);
    }
}

// Bounded type parameter example

class boundedSample<T extends Number> //Number is a class that only allows numeric types like Integer, Double, etc same as another class are allowd
{
    private T number;

    public void setNumber(T number) {
        this.number = number;
    }

    public T getNumber() {
        return number;
    }
}


public class genrics {
    public static void main(String[] args) {
        // Generics in Java

        // Generics allow you to create classes, interfaces, and methods with a placeholder for the type of data they operate on.

        // Example of a generic class

        // 1. Create a generic class Box<T> that can hold any type of object.

        Box<Integer> integerBox = new Box<>();
        integerBox.setContent(123);
        System.out.println("Integer Box Content: " + integerBox.getContent());

        Box<String> stringBox = new Box<>();
        stringBox.setContent("Hello Generics");
        System.out.println("String Box Content: " + stringBox.getContent());

        // 2. Create a generic class Pair<K, V> that can hold a pair of objects of any types.

        System.out.println("\nPair Example:\n");

        pair<String, Integer> pair = new pair<>("Age", 25);
        System.out.println("Key: " + pair.getKey() + ", Value: " + pair.getValue() );
        
        pair<Integer, String> pair2 = new pair<>(1, "One");
        System.out.println("Key: " + pair2.getKey() + ", Value: " + pair2.getValue() );


        // genric method example

        System.out.println("\nGeneric Method Example:\n");
        sample sampleObj = new sample();

        sampleObj.display("Hello, World!"); // String
        sampleObj.display(42); // Integer


        // Bounded type parameter example

        System.out.println("\nBounded Type Parameter Example:\n");

        boundedSample<Integer> intSample = new boundedSample<>();
        intSample.setNumber(100);
        System.out.println("Integer Value: " + intSample.getNumber());

        boundedSample<Double> doubleSample = new boundedSample<>();
        doubleSample.setNumber(3.14);
        System.out.println("Double Value: " + doubleSample.getNumber());

        /*boundedSample<String> StringSample = new boundedSample<>();
        StringSample.setNumber("Hello, Bounded Generics!");
        System.out.println("String Value: " + StringSample.getNumber());*/ // This will cause a compile-time error because String is not a subclass of Number.



    }

}



