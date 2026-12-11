package Recursion;

import java.util.Scanner;

public class PalindromeStr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string");
        String s = sc.next();
        char[] arr = s.toLowerCase().toCharArray();
        int i =0 ;
        System.out.println(Result(arr,i));


    }
    public static boolean Result(char[]arr,int i){
        if(i >= arr.length/2) return true;
        if(arr[i]!= arr[arr.length-i-1]) return false;
        i++;
        Result(arr,i);
      return true;
    }
}
