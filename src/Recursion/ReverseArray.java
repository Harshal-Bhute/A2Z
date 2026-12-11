package Recursion;

import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Num of elements");
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int i = 0;
        Reverse(arr,i);
        for (int a : arr){
            System.out.print(a+" ");
        }

    }

        public static void Reverse(int[] arr,int i){
            if(i>=arr.length/2) return;
            swapNum(arr,i);
            i++;
            Reverse(arr,i);
        }



        public static void swapNum(int[]arr,int i){
            int temp = arr[i];
            arr[i] = arr[arr.length - i - 1];
            arr[arr.length - i - 1] = temp;
        }

    }

