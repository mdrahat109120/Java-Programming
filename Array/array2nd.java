import java.util.Arrays;
import java.util.Scanner;

public class array2nd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int[] arr1 = {11, 12, 13, 14};
        System.out.println(arr1.length);//length of array
        System.out.println(arr1[2]);//array[index]
        arr1[1]=23;                //array[index]=value
        System.out.println(Arrays.toString(arr1));//print array
        
    }
}