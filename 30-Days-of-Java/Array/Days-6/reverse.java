import java.util.Arrays;

class Solution {
    void s_arr_reverse() {
        int[] arr = { 1, 2, 3, 5, 8, 9 };
        int[] rev = new int[arr.length];
        int j = 0;
        for (int i = arr.length - 1; i >= 0; i--) {
            rev[j] = arr[i];
            j++;
        }
        System.out.println("Reverse array is :" + Arrays.toString(rev));
    }
}

public class reverse {
    public static void main(String[] args) {
        Solution obj = new Solution();
        obj.s_arr_reverse();
    }
}