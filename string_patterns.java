public class string_patterns {

public  void traversal(){
    String str = "hello world";
    for(int i =0;i<str.length();i++){
        System.out.print(str.charAt(i)+" ");
    }
}

public void reverse(){
    String name = " nagulan";
    //method 1 using loops
    for(int i =name.length()-1;i>=0;i--){
        System.out.print(name.charAt(i));

    }
    //method 2 using StringBuilder
    String reversed = new StringBuilder(name).reverse().toString(); // reverse value of name and convert it to string
    System.out.println(reversed);

    //method 3 using two pointer approach
    char[] arr = name.toCharArray();
    int left =0;
    int right = name.length()-1;

    while(left<right){
        char temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++;
        right--;

    }
    System.out.println(arr);
}

public void palindrome(){
    String name = "madam";
    //method 1 - reverse and compare

    String reversed = new StringBuilder(name).reverse().toString();
    System.out.println(reversed);
    if(name.equals(reversed)){
        System.out.println("palindrome");
    }else{
        System.out.println("not palindrome");
    }

    //method 2 - two pointer approach
    int left =0;
    int right = name.length()-1;
    
    while(left< right){
        if(name.charAt(left)!= name.charAt(right)){
            System.out.println("not palindrome");
            return;
        }
    }
    System.out.println("palindrome");
    

}

    public void frequency(){
        
    }
public static void main(String[] args) {
        string_patterns sp = new string_patterns();
        //sp.traversal();
        //sp.reverse();
        sp.palindrome();
    }
}