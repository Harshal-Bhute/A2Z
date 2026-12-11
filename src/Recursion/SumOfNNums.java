package Recursion;

import java.util.Scanner;
//parameterised Way
public class SumOfNNums {
    /*   public static void Result(int i, int sum){
        if(i<1){
            System.out.println(sum);
            return;
        }

        sum+=i;
        i--;
        //System.out.println(sum);
        Result(i,sum);

    } */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i=sc.nextInt();
        //int sum = 0 ;
        System.out.println(Result(i));

    }
    public static int Result(int n){
        if(n==0) return 0 ;
        return n + Result(n-1);
    }

}
