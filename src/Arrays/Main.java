package Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int []numbers2=new int[5];
        System.out.println("enter the number:");
        Arrays_operation arr = new Arrays_operation();

        //int []numbers={1,2,3,4,5};

       // arr.Traversal(numbers2);
       // arr.Traversal2(numbers2);
        arr.ReversTraversal(numbers2);
        arr.insert(numbers2,input);

       // System.out.println(Arrays.toString(numbers2));


        }


    }

