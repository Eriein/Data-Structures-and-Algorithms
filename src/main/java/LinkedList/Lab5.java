package LinkedList;

import java.util.Arrays;
import java.util.Random;

public class Lab5 {

    public static void main(String[] args) {
        question1();
        System.out.println("\n");
        question2();
        System.out.println("\n");
        question3();
    }
    // Measure the Time Complexity of Linear Search
    private static void question1() {
            int[] sizes = {1000, 10000, 100000, 1000000, 10000000};
            for (int size : sizes) {
                int[] testArray = new int[size];
                for (int i = 0; i < size; i++) {
                    testArray[i] = i + 1;
                }
                long startTime = System.nanoTime();

                long result = linearSearch(testArray, testArray.length);

                long endTime = System.nanoTime();

                double duration = (endTime - startTime) / 1_000_000.0;

                System.out.println("Array size: " + size + ", linearSearch target: " + result + ", Time taken: " + duration
                        + " ms");
            }
    }
    // Compare Time Complexity of Bubble Sort and Insertion Sort
    private static void question2() {
        int[] sizes = {500, 1_000, 5_000, 10_000};
        Random rand = new Random();
        for(int size :sizes) {
            int[] testArray = new int[size];
            for(int i = 0; i < size; i++) {
                testArray[i] = rand.nextInt(1, size + 1);
            }
            int[] copyArray = testArray.clone();
            long startTime = System.nanoTime();

            bubbleSort(testArray);
            long endTime = System.nanoTime();

            double duration = (endTime - startTime) / 1_000_000.0;

            System.out.println("Array size: " + size + " Bubble Sort Time taken: " + duration
                    + " ms");

            startTime = System.nanoTime();

            insertionSort(copyArray);
            endTime = System.nanoTime();

            duration = (endTime - startTime) / 1_000_000.0;

            System.out.println("Array size: " + size + " Insertion Sort Time taken: " + duration
                    + " ms");
        }
    }

    // Analyze Time Complexity of Binary Search
    private static void question3() {
        Random rand = new Random();
        int[] sizes = {1_000, 10_000, 100_000, 1_000_000};
        for (int size : sizes) {
            int[] testArray = new int[size];
            for (int i = 0; i < size; i++) {
                testArray[i] = rand.nextInt(1, size + 1);
            }
            Arrays.sort(testArray);
            long startTime = System.nanoTime();
            int beginning = binarySearch(testArray, testArray[0]);
            long endTime = System.nanoTime();

            double duration = (endTime - startTime) / 1_000_000.0;

            System.out.println("Array size: " + size + ", Binary Search target at beginning: " + beginning + ", Time taken: " + duration
                    + " ms");
            startTime = System.nanoTime();
            int middle = binarySearch(testArray, testArray[size / 2]);
            endTime = System.nanoTime();
            duration = (endTime - startTime) / 1_000_000.0;

            System.out.println("Array size: " + size + ", Binary Search target at middle: " + middle + ", Time taken: " + duration
                    + " ms");


            startTime = System.nanoTime();
            int end = binarySearch(testArray, testArray[size - 1]);
            endTime = System.nanoTime();
            duration = (endTime - startTime) / 1_000_000.0;

            System.out.println("Array size: " + size + ", Binary Search target at end: " + end + ", Time taken: " + duration
                    + " ms");
            System.out.println();

        }
    }


    private static long linearSearch(int[] array, int target) {
        for(int i = 0; i < array.length; i++) {
            if(array[i] == target) {
                return array[i];
            }
        }
        return -1;
    }

    private static void bubbleSort(int[] array) {
        boolean hasSwapped = true;
        // if you swap something then you need to go through the array again
            do {
                hasSwapped = false;
                for (int i = 0; i < array.length - 1; i++) {
                    if (array[i] > array[i + 1]) {
                        hasSwapped = true;
                        int temp = array[i];
                        array[i] = array[i + 1];
                        array[i + 1] = temp;
                    }
                }
            } while (hasSwapped);
        }

    private static void insertionSort(int[] array) {
        // 3425 -> 2345
        for(int i = 1; i < array.length; i++) {
            int current = array[i];

            int j = i - 1;
            while(j >= 0 && array[j] > current) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = current;
        }
    }

    private static int binarySearch(int[] array, int target) {
        int low = 0;
        int high = array.length - 1;
        while(low <= high) {
            int mid = (low + high) / 2;
            if(target > array[mid]) {
                low = mid + 1;
            }else if(target < array[mid]) {
                high = mid - 1;
            }else {
                return array[mid];
            }
        }
        return -1;
    }

}