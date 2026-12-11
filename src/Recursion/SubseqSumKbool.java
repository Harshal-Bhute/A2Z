package Recursion;

import java.util.ArrayList;

public class SubseqSumKbool {
    public static void main(String[] args) {
        int[] arr={1,2,1};
        int k = 2 ;
        ArrayList<Integer> arr1 = new ArrayList<>();
        int sum = 0 ;
        int idx = 0 ;
        print(arr1,arr,sum,idx,k);
    }
    public static boolean print(ArrayList<Integer>arr1,int[]arr,int sum,int idx,int k){
        if(idx==arr.length){
            if(sum==k){
                for(Object i : arr1){
                    System.out.print(i+ " ");
                }
                return true;
            }
            return false;
        }
        //take
        arr1.add(arr[idx]);
        sum +=arr[idx];
        if(print(arr1,arr,sum,idx+1,k)==true) return true;

        sum -=arr[idx];
        arr1.remove((Integer) arr[idx]);
        if(print(arr1,arr,sum,idx+1,k)==true) return true;

        return false;
    }
}

