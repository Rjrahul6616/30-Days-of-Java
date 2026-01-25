import java.util.Scanner;
import java.util.Arrays;

class Solution {
    void s_arr_total_element(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            count++;
        }
        System.out.println("Total elements are: " + count);
    }
}

public class input_total_element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the elements in array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Elements in the array are: " + Arrays.toString(arr));

        Solution obj = new Solution();
        obj.s_arr_total_element(arr);

        sc.close();
    }
}
