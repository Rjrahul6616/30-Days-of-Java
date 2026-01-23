import java.util.Scanner;

class Solution {
    void s_arr_highest_value(int[] arr) {
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Highest elements is  : " + max);
    }
}

public class user_input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array : ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println(" Enter the elements in the array : ");
        for (int j = 0; j < n; j++) {
            arr[j] = sc.nextInt();
        }

        Solution obj = new Solution();
        obj.s_arr_highest_value(arr);

    }
}
