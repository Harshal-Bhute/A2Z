package Recursion;

import java.util.ArrayList;

public class SubseqSumK {
    public static void main(String[] args) {
        int[] arr={1,2,1};
        int k = 2 ;
        ArrayList<Integer> arr1 = new ArrayList<>();
        int sum = 0 ;
        int idx = 0 ;
        print(arr1,arr,sum,idx,k);
    }
    public static void print(ArrayList<Integer>arr1,int[]arr,int sum,int idx,int k){
        if(idx==arr.length){
            if(sum==k){
                for(Object i : arr1){
                    System.out.print(i+ " ");
                }
                System.out.println();
            }
            return;
        }
        //take
        arr1.add(arr[idx]);
        sum +=arr[idx];
        print(arr1,arr,sum,idx+1,k);

        sum -=arr[idx];
        arr1.remove((Integer) arr[idx]);
        print(arr1,arr,sum,idx+1,k);
    }
}
