import java.util.Scanner;

public class BubbleSort {
    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
                int n = sc.nextInt();
                int[] arr = new int[n];
                for (int i = 0; i < arr.length; i++) {
                    arr[i] = sc.nextInt();
                }

                arrSort(arr); // Fixed: removed 'n' parameter

                for (int num : arr) { // Fixed: changed <= to <
                    System.out.print(num +"\t");
                }
                sc.close(); // Added: close scanner
            }

            public static void arrSort(int[] arr) { // Fixed: changed return type to void
            boolean swapped ;
                for (int i = arr.length-1; i >= 0; i--) {
                    swapped = false;

                    for (int j = 0;  j < i ; j++) {
                        if (arr[j] > arr[j+1]) {
                            // Swap elements
                            int temp = arr[j];
                            arr[j] = arr[j+1];
                            arr[j+1] = temp;
                            swapped=true;
                        }
                    }
                    if (!swapped) {
                        break;
                    }


                }
            }
        }
