package arrays;

public class IndexOf {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 15, 20};
        int x = 10;
        int index = indexOfFirstGE(a, x, 0, a.length - 1);
        System.out.println("Index of first element >= " + x + " is: " + index);
    }
    private static int indexOfFirstGE(int[] arr, int x, int low, int high) {
        if(low >= high) {
            return -1;
        }else{
            int mid = (low + high) / 2;
            if(arr[mid] >= x) {
                return mid;
            }else if(x < arr[mid]) {
                return indexOfFirstGE(arr, x, low, mid - 1);
            }else {
                return indexOfFirstGE(arr, x, mid + 1, high);
            }
        }
    }
}
