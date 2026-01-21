class solution {
    void s_arr_max_value() {
        int max = 0;
        int[] arr = { 5, 8, 6, 4, 7, 9 };
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println("Maximum value in array is: " + max);
    }

    void s_arr_min_value() {
        int[] arr = { 9, 5, 3, 2, 7, 1 };
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (min > arr[i]) {
                min = arr[i];
            }

        }
        System.out.println("Minimum value is : " + min);
    }

    void s_arr_compare() {
        int[] arr = { 5, 8, 3, 1, 1, 4, 7, 6, 4 };
        int x = 4;
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            if (x == arr[i]) {

                System.out.println("Element x is " + x + " found at position index : " + i);
                found = true;
                return;
            }
        }
        System.out.println("Element x is not found  ");
    }

}

public class min_max {
    public static void main(String[] args) {
        solution obj = new solution();
        obj.s_arr_max_value();
        obj.s_arr_compare();
        obj.s_arr_min_value();

    }
}
