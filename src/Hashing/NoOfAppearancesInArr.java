package Hashing;

import java.util.Scanner;

public class NoOfAppearancesInArr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        }

        //hash arr
        int[] hash = new int[n+1];
        for (int i = 0; i < n; i++) {
            hash[arr[i]]+=1;
        }

        //fetching
        int k = sc.nextInt();
        for (int i = 0; i < k; i++) {
            int el = sc.nextInt();
            System.out.println(el+"->"+hash[el]);
        }
    }
}
