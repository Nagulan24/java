import java.util.*;

public class array {
    public static void main(String[] args) {
        //array basic

            System.out.println("Array Basics");
            int[] arr = new int[5]; // declaration

            arr[0]= 10; 
            arr[1]= 20;
            arr[2]= 30;
            arr[3]= 40;
            arr[4]= 50;

            System.out.println(arr[0]); // 10
            System.out.println(arr[2]); // 30
            System.out.println(arr[4]); // 50
            System.out.println(arr.length); // 5

            // array initialization
            int[] arr1 = {100, 200, 300, 400, 500}; // direct initialization

            int[] arr2 = new int[]{10, 20, 30, 40, 50}; // using new keyword with values

            System.out.println(Arrays.toString(arr1)); 
            System.out.println(Arrays.toString(arr2)); // [10, 20, 30, 40, 50]

            //default values of array elements
            int[] arr3 = new int[5]; // default value is 0 for int
            System.out.println(Arrays.toString(arr3)); // [0, 0, 0, 0, 0]

        // array operations
            int[] arr4 = {10, 20, 30, 40, 50};

            // length of array
            System.out.println(arr4.length); // 5

            // accessing elements
            System.out.println(arr4[0]); // 10
            System.out.println(arr4[2]); // 30

            // iterating through array
            for(int i=0; i<arr4.length; i++){
                System.out.print(arr4[i] + " "); // 10 20 30 40 50 
            }
            System.out.println();

            for(int num : arr4){
                System.out.print(num + " "); // 10 20 30 40 50 
            }
            System.out.println();

            //updating elements
            arr4[0] = 100;
            System.out.println(arr4[0]); // 100

            //inserting elements
            // In Java, arrays have a fixed size. To "insert" an element, you would typically create a new array with a larger size and copy the elements over. Here's an example of how to do that

            int[] newArr = new int[arr4.length + 1];
            for(int i=0; i<arr4.length; i++){
                newArr[i] = arr4[i];
            }
            newArr[newArr.length - 1] = 60; // inserting 60 at the end
            arr4 = newArr; // reassigning arr4 to the new array

            System.out.println(Arrays.toString(arr4)); // [100, 20, 30, 40, 50, 60]

            //deleting elements
            // Similar to insertion, to "delete" an element, you would create a new array
            int deleteIndex = 2; // index of the element to delete (30)
            int[] newArr2 = new int[arr4.length - 1];
            for(int i=0, j=0; i<arr4.length; i++){
                if(i != deleteIndex){
                    newArr2[j++] = arr4[i];
                }
            }

            arr4 = newArr2; // reassigning arr4 to the new array
            System.out.println(Arrays.toString(arr4)); // [100, 20, 40, 50, 60]

            //copying arrays
            int[] copyArr = Arrays.copyOf(arr4, arr4.length);
            System.out.println(Arrays.toString(copyArr)); // [100, 20, 40, 50, 60]

            //clone arrays
            int[] cloneArr = arr4.clone();
            System.out.println(Arrays.toString(cloneArr)); // [100, 20, 40, 50, 60]


        //array traversal
            System.out.println("\nArray Traversal");
            int[] arr5 = {1, 2, 3, 4, 5};

            // using for loop
            for(int i=0; i<arr5.length; i++){
                System.out.print(arr5[i] + " "); // 1 2 3 4 5 
            }
            System.out.println();

            // using enhanced for loop
            for(int num : arr5){
                System.out.print(num + " "); // 1 2 3 4 5 
            }
            System.out.println();

            // using while loop
            int i = 0;
            while(i < arr5.length){
                System.out.print(arr5[i] + " "); // 1 2 3 4 5 
                i++;
            }
            System.out.println();

        //array utilities methods
            System.out.println("\nArray Utilities");
            int[] arr6 = {5, 2, 8, 1, 3};

            // sorting
            Arrays.sort(arr6);
            System.out.println(Arrays.toString(arr6)); // [1, 2, 3, 5, 8]

            // searching
            int index = Arrays.binarySearch(arr6, 3);
            System.out.println(index); // 2 (index of element 3)

            // filling
            int[] arr7 = new int[5];
            Arrays.fill(arr7, 10);
            System.out.println(Arrays.toString(arr7)); // [10, 10, 10, 10, 10]

            //toString
            System.out.println(Arrays.toString(arr6)); // [1, 2, 3, 5, 8]

            // equals
            int[] arr8 = {1, 2, 3};
            int[] arr9 = {1, 2, 3};
            System.out.println(Arrays.equals(arr8, arr9)); // true

            //copyOf
            int[] arr10 = Arrays.copyOf(arr8, arr8.length);
            System.out.println(Arrays.toString(arr10)); // [1, 2, 3]

        // multidimensional arrays
            System.out.println("\nMultidimensional Arrays");
            int[][] multiArr = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
            };

            // accessing elements
            System.out.println(multiArr[0][0]); // 1
            System.out.println(multiArr[1][1]); // 5
            System.out.println(multiArr[2][2]); // 9

            System.out.println("");
            // iterating through multidimensional array
            for(int k=0; k<multiArr.length; k++){
                for(int j=0; j<multiArr[k].length; j++){
                    System.out.print(multiArr[k][j] + " "); 
                }
                System.out.println();
            }

            //jagged arrays
            System.out.println("\nJagged Arrays");
            int[][] jaggedArr = {
                {1, 2},
                {3, 4, 5},
                {6}
            };
            for(int k=0; k<jaggedArr.length; k++){
                for(int j=0; j<jaggedArr[k].length; j++){
                    System.out.print(jaggedArr[k][j] + " ");
                }
                System.out.println();
            }

    }
}
