package Recursion;

import java.util.ArrayList;

public class Subseq {
    public static void main(String[] args) {
        int[] arr={1,2,3};
        ArrayList<Integer> arr1 =  new ArrayList<>();
        int idx=0 ;
        Result(arr1,arr, idx);

    }

    public static void Result(ArrayList<Integer> arr1,int[] arr,int idx){
        if(idx == arr.length){
            for (Object i : arr1){
                System.out.print(i+" ");
            }

            if(arr1.size()==0){
                System.out.println("{}");
                return;
            }
            System.out.println();
            return;

        }

        //not take ...calling without adding
        Result(arr1,arr,idx+1);

        //not take.....adding and then calling
        arr1.add(arr[idx]);
        Result(arr1,arr,idx+1);
        arr1.remove((Integer) arr[idx]);

    }

}
