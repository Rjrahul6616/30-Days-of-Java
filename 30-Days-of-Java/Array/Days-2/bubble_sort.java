class Solution {
    void bubbleSingleArray() {
        int[] arr = {7, 5, 8, 6, 1};

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // print sorted array
        System.out.print("Sorted array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}

public class bubble_sort {
    public static void main(String[] args) {
        Solution sc = new Solution();
        sc.bubbleSingleArray();
    }
}
