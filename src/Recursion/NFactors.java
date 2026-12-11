package Recursion;

import java.util.Scanner;

public class NFactors {
    public static int Result(int n ){
        if(n==1) return 1;
        return n * Result(n-1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(Result(n));
    }
}
