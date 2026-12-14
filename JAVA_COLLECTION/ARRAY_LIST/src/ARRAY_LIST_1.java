import java.util.Arrays;
import java.util.Scanner;

public class ARRAY_LIST_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Hello world!");
        int []new_array =  new int [5];
        for (int i = 0;i<new_array.length;i++){
            new_array[i] = input.nextInt();
        }
            System.out.println(Arrays.toString(new_array));
    }
}