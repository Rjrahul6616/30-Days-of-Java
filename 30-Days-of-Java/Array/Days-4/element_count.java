class Solution {
    void s_arr_total_element() {
        int[] arr = { 5, 7, 8, 3, 1 };
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            count++;

        }
        System.out.println("Total element is :" + count);
    }
}

public class element_count {
    public static void main(String[] args) {
        Solution obj = new Solution();
        obj.s_arr_total_element();
    }
}