package Hashing;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class NoOFAppUsingHashMap {
    public static void main(String[] args) {

        //array input
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(mostFrequentElement(arr));
    }


        public static  int mostFrequentElement(int[] arr) {

            HashMap<Integer, Integer> map = new HashMap<>();
            for (int i = 0; i < arr.length; i++) {
                map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
            }

            int max = 0;
            int el = 0;
            for(Map.Entry<Integer,Integer> entry : map.entrySet()) {
                int key = entry.getKey();
                int count = entry.getValue();
                if (count > max) {
                    max = count;
                    el = key;
                }
            }
            return el;
        }

}





