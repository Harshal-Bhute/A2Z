package Recursion;

import java.util.Scanner;

public class MulRecursionCall {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(Result(n));

    }

    public static int Result(int n){
        if(n<=1)return n;
        int last = Result(n-1);
        int slast = Result(n-2);
      return last+slast;
    }
}
