package Recursion;

import java.util.ArrayList;

public class SubseqCount {
    public static void main(String[] args) {
        int[] arr={1,2,1};
        int k = 2 ;
        int sum = 0 ;
        int idx = 0 ;
        System.out.println(print(arr,sum,idx,k));
    }
    public static int print(int[]arr,int sum,int idx,int k){
        //if array contains positives only ;
        if(sum>k)return 0;
        
        if(idx== arr.length){
            //condition satisfied
            if(sum==k)return 1;
            //condition not satisfied
            else return 0;
        }
        //take
        sum +=arr[idx];
       int l = print(arr,sum,idx+1,k);

       //not take
       sum -=arr[idx];
       int r = print(arr,sum,idx+1,k);

       return l+r;
    }
}
