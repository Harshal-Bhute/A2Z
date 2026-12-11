package Hashing;

import java.util.Scanner;

//Division method
public class NoOfAppearancesInArr2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt() % 10;
        }

        //hash arr
        int[] hash = new int[10];  // if in constraint len is given as 10 as max
        for (int i = 0; i < n; i++) {
            hash[arr[i]]+=1;
        }

        int k = sc.nextInt();
        for (int i = 0; i < k; i++) {
            int el = sc.nextInt();
            System.out.println(el+"->"+(hash[el]%10));
        }
        //System.out.println(hash.length);
    }
}
