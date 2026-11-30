public class string {
    public static void main(String[] args) {
            //string creation
            String s1 = "hello"; // string literal
            String s2 = new String("hello"); // string object

            // declaration
            String name ;

            // initialization
            name = "hello";
            System.out.println(name);

            //reasignment
            name = "world";
            System.out.println(name);

        // basic string operations
            String str1 = "hello";
            String str2 = "world";

            // character at index
            System.out.println(str1.charAt(0)); // h
            System.out.println(str1.charAt(1)); // e
            System.out.println(str1.charAt(2)); // l
            System.out.println(str1.charAt(3)); // l
            System.out.println(str1.charAt(4)); // o

            // concatenation
            System.out.println(str1 + " " + str2); 

            // length
            System.out.println(str1.length()); 
        
            String value = " ";
            System.out.println(value.isEmpty()); // false, because it contains a space character
            System.out.println(value.isBlank()); // true, because it contains only whitespace characters

            // string comparison
                // == operator compares references, not values
                // equals() method compares values
            String value1 = "nagulan";
            String value2 = "nagulan";
            String value3 = new String("nagulan");

            System.out.println(value1 == value2); // true
            System.out.println(value1 == value3); // false, because value3 is a new string object

            System.out.println(value2.equals(value3)); // true

            // searching inside a string
            System.out.println("");
            System.out.println("Searching inside a string");

            String str = "hello world";
            System.out.println(str.contains("world")); // true
            System.out.println(str.indexOf('o')); // 4
            System.out.println(str.indexOf("world")); // 6
            System.out.println(str.lastIndexOf('o')); // 7
            System.out.println(str.startsWith("h")); // true
            System.out.println(str.endsWith("d")); // true

            //extracting substrings
            System.out.println("");
            System.out.println("Extracting substrings");

            String str3 = "hello world";
            System.out.println(str3.substring(6)); // world
            System.out.println(str3.substring(0, 5)); // hello

            //changing case
            System.out.println("");
            System.out.println("Changing case");

            String str4 = "hello world";
            System.out.println(str4.toUpperCase()); // HELLO WORLD  
            System.out.println(str4.toLowerCase()); // hello world
            System.out.println(str4); // hello world, original string is unchanged

            // removing space
            System.out.println("");
            System.out.println("Removing space");

            String str5 = "   hello world   ";
            System.out.println(str5.trim()); // hello world
            System.out.println(str5.strip()); // hello world

            // replacing characters and substrings
            System.out.println("");
            System.out.println("Replacing characters and substrings");

            String str6 = "hello world123";
            System.out.println(str6.replace('o', 'a')); // hella warld
            System.out.println(str6.replace("world", "java")); // hello java
            System.out.println(str6.replaceFirst("l", "L")); // heLLo worLd, it only replaces the first occurrence of 'l'

            System.out.println(str6.replaceAll("l", "L")); // heLLo worLd, it replaces all occurrences of 'l'

            System.out.println(str6.replaceAll("123", "")); // hello world

            // converting string to char array
            System.out.println("");
            System.out.println("Converting string to char array");

            String str7 = "hello world";
            char[] charArray = str7.toCharArray();
            for (char c : charArray) {
                System.out.print(c + " "); // h e l l o   w o r l d
            }



        // immutability of strings
            String str8 = "hello";
            str8.concat(" world");
            System.out.println(str8); // hello

            // reasignment of the string variable to the new string

            String str9 = str8.concat(" world");
            System.out.println(str8); // hello
            System.out.println(str9); // hello world

            // reference assignments

            String str10 = "hello";
            String str11 = str10;
            System.out.println(str10); // hello
            System.out.println(str11); // hello

            str10 = "world";
            System.out.println(str10); // world
            System.out.println(str11); // hello


        // string formatting
            String name1 = "nagulan";
            int age = 25;
            String formattedString = String.format("My name is %s and I am %d years old.", name1, age);
            System.out.println(formattedString); // My name is nagulan and I am 25 years old.

           //control decimal places
            double pi = 3.14159265359;
            String formattedPi = String.format("%.2f", pi);
            System.out.println(formattedPi); // 3.14

           

            

    }
}
