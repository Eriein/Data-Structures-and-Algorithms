package arrays;

import java.util.Arrays;

public class RemoveAll {
    public static void main(String[] args) {
        int[] arr = {4, 2, 9, 2, 5, 2};
        int newLength = removeAll(arr, 2);
        System.out.println(Arrays.toString(arr));
        System.out.println("new length: " + newLength);
    }
    private static int removeAll(int[] arr, int x) {
        // shift values not equal to x to the front
        int count = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] != x){
                arr[count] = arr[i];
                count++;
            }
        }
        // mark rest of the array with -1
        for(int i = count; i < arr.length; i++) {
            arr[i] = -1;
        }
        return count;
    }

}
