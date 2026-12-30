package Arrays;
import java.util.Scanner;
public class Arrays_operation {
    public void Traversal(int[] a) {
        System.out.println("the element are :");
        for (int i = 0; i < a.length; i++) {
            System.out.println("Index is [" + i + "]=" + a[i]);
        }
    }
    public void Traversal2(int[] a) {
        System.out.println("the element are :");
        for (int e : a) {
            System.out.println(e);
        }
    }
    public void ReversTraversal(int[] a) {
        System.out.println("the element are :");
        for (int i = a.length - 1; i >= 0; i--) {

            System.out.println("Index is [" + i + "]=" + a[i]);
        }
    }
    public void insert(int []a,Scanner input){
        System.out.println("enter "+a.length+"number");
        for (int i = 0; i < a.length; i++) {
           a[i]=input.nextInt();;
        }
    }


    }






