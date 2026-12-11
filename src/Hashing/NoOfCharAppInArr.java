package Hashing;

import java.util.Scanner;
//if string has lowercase alphabets only

public class NoOfCharAppInArr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n = sc.next();

        char[] arr = new char[26];
        for (int i = 0; i < n.length(); i++) {
            arr[ n.charAt(i)-'a']+=1;
        }

        int k = sc.nextInt();
        for (int i = 0; i < k; i++) {
            String el = sc.next();
            System.out.println(el+"->"+(int)arr[el.charAt(0) -'a']);
        }
    }

}

//same will go for the string having uppercase alphabets only

// if the string contains ombination of both lowercase and upper case letter we will declare the hash arr of size 256 and
// have no need to do sub operation