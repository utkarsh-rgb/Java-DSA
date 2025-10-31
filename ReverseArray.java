public class ReverseArray {
    public static void bfs(int[] arr) {
        int n = arr.length;
        // make the temp array
        int[] temp = new int[n];

        for (int i = 0; i < n; i++) {
            temp[i] = arr[n - i - 1];
        }

        for (int i = 0; i < n; i++) {
            arr[i] = temp[i];
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
           System.out.println();
    }
public static void twoPointer(int[] arr) {
    int n = arr.length;
    int start = 0;
    int end = n - 1;

    // Reverse the array using two-pointer approach
    while (start < end) {
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
        start++;
        end--;
    }

    // Print the reversed array
    for (int i = 0; i < n; i++) {
        System.out.print(arr[i] + " ");
    }
    System.out.println(); // Move to a new line after printing
}

    public static void main(String[] args) {
        int[] nums = { 1, 2, 3, 4, 5 };
        // System.out.print("BFS Temporary Approach: ");
        // bfs(nums);
        System.out.print("Two Pointer Approach: ");
        twoPointer(nums);

    }
}
