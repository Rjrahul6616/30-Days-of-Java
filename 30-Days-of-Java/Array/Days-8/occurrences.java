class Solution {
    void s_arr_occurrences_count() {
        int[] arr = { 2, 5, 8, 6, 3, 2, 1 };
        int count = 0;
        int x = 2;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                count++;
            }
        }
        System.out.println("s_arr_occurrences_count of element " + x + " is " + count);
    }
}

public class occurrences {
    public static void main(String[] args) {
        Solution obj = new Solution();
        obj.s_arr_occurrences_count();
    }
}