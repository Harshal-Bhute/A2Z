package Recursion;

import java.util.Scanner;

public class Names {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int count=0;
        printName(count,num);

    }
    public static  void printName(int count,int num){
        //String name="harry";
        if(count==num) return;
        count++;
        printName(count,num);
        System.out.println(count);
    }
}
