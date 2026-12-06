import java.util.Arrays;
import java.util.Scanner;

public class userInput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of the array");
        int size = sc.nextInt();
        int [] arr1 = new int[size];
        for(int i=0; i<size; i++){
          System.out.println("enter the element");
          int elem = sc.nextInt();
          arr1[i] = elem;
        }
        System.out.println(Arrays.toString(arr1));
          
      
    }
}