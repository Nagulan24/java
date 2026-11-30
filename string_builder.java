public class string_builder {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();// creating a string builder object

        StringBuilder sb1 = new StringBuilder("age "); // creating a string builder object with initial value

        StringBuilder sb2 = new StringBuilder(10); // creating a string builder object with initial capacity

        // appending values

        sb.append("hello"); 
        System.out.println(sb); // hello

        // appending multiple values

        sb1.append( 20);
        System.out.println(sb1); // age 20
        sb1.append(" years old");
        System.out.println(sb1); // age 20 years old

        // inserting values
        sb1.insert(4, " is "); // inserting a string at index 4
        System.out.println(sb1); // age  is 20 years old

        // deleting values
        sb1.delete(4, 8); 
        System.out.println(sb1); // age 20 years old

        sb1.deleteCharAt(11);
        System.out.println(sb1); // age 20 year old

        // replacing values
        sb1.replace(4, 6, "30");
        System.out.println(sb1); // age 30 year old

        // reversing values
        sb1.reverse();
        System.out.println(sb1); // dlo rae 03 ega
        sb1.reverse();
        System.out.println(sb1); // age 30 year old

        //setcharAt
        sb1.setCharAt(0, 'A');
        System.out.println(sb1); // Alo rae 03 ega

        //capacity
        StringBuilder sb3 = new StringBuilder();
        System.out.println(sb3.capacity()); // 16 , because the default capacity of a StringBuilder is 16 characters
        sb3.append("hello");
        System.out.println(sb3.capacity()); // 16
        

        //toString
        String str = sb3.toString();
        System.out.println(str); // hello, it converts the StringBuilder to a String




    // advance string concepts

    // string.valueOf() method is used to convert different primitive data types to string
    
        int num = 10;
        String str1 = String.valueOf(num);
        System.out.println(str1); // 10

        double num1 = 10.5;
        String str2 = String.valueOf(num1);
        System.out.println(str2); // 10.5

        boolean bool = true;
        String str3 = String.valueOf(bool);
        System.out.println(str3); // true

        char ch = 'a';
        String str4 = String.valueOf(ch);
        System.out.println(str4); // a

        // char array to string
        char[] arr = {'h', 'e', 'l', 'l', 'o'};
        String str5 = String.valueOf(arr);
        System.out.println(str5); // hello

        // null to string
        String str6 = String.valueOf((String)null);
        System.out.println(str6); // null

    // toString() method is used to convert different primitive data types to string, using wrapper classes
        int num2 = 20;
        String str7 = Integer.toString(num2);
        System.out.println(str7); // 20

        double num3 = 20.5;
        String str8 = Double.toString(num3);
        System.out.println(str8); // 20.5

        boolean bool1 = false;
        String str9 = Boolean.toString(bool1);
        System.out.println(str9); // false

        char ch1 = 'b';
        String str10 = Character.toString(ch1);
        System.out.println(str10); // b

    // string to primitive data types
        String str11 = "30";
        int num4 = Integer.parseInt(str11);
        System.out.println(num4); // 30

        String str12 = "30.5";
        double num5 = Double.parseDouble(str12);
        System.out.println(num5); // 30.5

        String str13 = "true";
        boolean bool2 = Boolean.parseBoolean(str13);
        System.out.println(bool2); // true

        String str14 = "a";
        char ch2 = str14.charAt(0);
        System.out.println(ch2); // a

    

    }
}
