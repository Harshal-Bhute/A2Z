import java.util.Scanner;

class Arr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        arrSort(arr); // Fixed: removed 'n' parameter

        for (int i = 0; i < n; i++) { // Fixed: changed <= to <
            System.out.print(arr[i] + "\t");
        }
        sc.close(); // Added: close scanner
    }

    public static void arrSort(int[] arr) { // Fixed: changed return type to void
        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i; // Moved outside inner loop

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j; // Fixed: store index, not value
                }
            }

            // Swap elements
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }
}