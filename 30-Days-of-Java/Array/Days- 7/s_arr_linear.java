class Solution {
    void s_arr_linear() {
        int[] arr = { 5, 8, 6, 2, 7, 3 };
        int target = 6;
        for (int i = 0; i < arr.length; i++) {
            if (target == arr[i]) {
                System.out.println("element found " + target);
            }
            
        }
        else{
            System.out.println("Element not found ");
             }
    }
}

class s_arr_linear {
    public static void main(String[] args) {
        Solution obj = new Solution();
        obj.s_arr_linear();
    }
}