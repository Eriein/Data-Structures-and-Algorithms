package arrays;

import java.util.Arrays;
import java.util.Scanner;

class Lab1 {
    public static void main(String[] args) {
        // Task 1
        // Create arrays and fill it with elements
        int[] arr1 = {3, 2, 7, 9, 6,8};
        int[][] arr2 = {{3,6,8,9},{3,6,9,9},{3,4,6,9}};
        // do five tasks
//        sum(arr1, arr2);
//        findAddition(arr1);
//        printOdd(arr1, arr2);
//        findAverage(arr1, arr2);
//        printSquares(arr1, arr2);

        // Task 2
       // multiplication2D();

        // Task 3
        create3DArray();


    }



    public static void create3DArray() {
        int[][][] arr1 = {
                {
                 {1, 2, 4},
                 {2, 5, 5,6}
                },

                {
                 {6,9, 12, 23},
                 {12,42},
                 {21, 23}
                }
        };

        System.out.println("arr1: ");
        for(int i = 0; i < arr1.length; i++) {
            for(int j = 0; j < arr1[i].length; j++) {
                for(int k = 0; k < arr1[i][j].length; k++) {
                    System.out.print(arr1[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }

        // Change contents of first 2D to 1
        for(int j = 0; j < arr1[0].length; j++) {
            for (int k = 0; k < arr1[0][j].length; k++) {
                    arr1[0][j][k] = 1;
            }
        }

        System.out.println("Changed first 2D array: ");
        for(int i = 0; i < arr1.length; i++) {
            for(int j = 0; j < arr1[i].length; j++) {
                for(int k = 0; k < arr1[i][j].length; k++) {
                    System.out.print(arr1[i][j][k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }

    public static void multiplication2D() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the number of rows for the first matrix: ");
        int rows1 = scanner.nextInt();
        System.out.println("Enter the number of columns for the first matrix: ");
        int cols1 = scanner.nextInt();
        int[][] matrix1 = new int[rows1][cols1];

        System.out.println("Enter the number of rows for the second matrix: ");
        int rows2 = scanner.nextInt();
        System.out.println("Enter the number of columns for the second matrix: ");
        int cols2 = scanner.nextInt();
        int[][] matrix2 = new int[rows2][cols2];

        System.out.println("Enter the elements for the first matrix: ");
        for(int i = 0; i < rows1; i++) {
            for(int j = 0; j < cols1; j++) {
                matrix1[i][j] = scanner.nextInt();
            }
        }

        System.out.println("Enter the elements for the second matrix: ");
        for(int i = 0; i < rows2; i++) {
            for(int j = 0; j < cols2; j++) {
                matrix2[i][j] = scanner.nextInt();
            }
        }

        System.out.println("First matrix:");
        for(int i = 0; i < rows1; i++) {
            for(int j = 0; j < cols1; j++) {
                System.out.print(matrix1[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("\n");

        System.out.println("Second matrix:");
        for(int i = 0; i < rows2; i++) {
            for(int j = 0; j < cols2; j++) {
                System.out.print(matrix2[i][j] + " ");
            }
            System.out.println();
        }

        int[][] result = new int[rows1][cols2];
        for(int i = 0; i < rows1; i++) {
            for(int j = 0; j < cols2; j++) {
                for(int k = 0; k < cols1; k++) {
                    result[i][j] = result[i][j] + (matrix1[i][k] * matrix2[k][j]);
                }
            }
        }
        System.out.println("Result: ");
        for(int i = 0; i < result.length; i++) {
            for(int j = 0; j < result[0].length; j++) {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void printSquares(int[] arr1, int[][] arr2) {
        System.out.println("SQUARE");
        for(int k = 0; k < arr1.length; k++) {
            System.out.println("arr1Square: "+ arr1[k] * arr1[k]);
        }

        for(int i = 0; i < arr2.length; i++) {
            for(int j = 0; j < arr2[0].length; j++) {
                System.out.println("arr2Square: "+ arr2[i][j] * arr2[i][j]);
            }
        }
        System.out.println();
    }

    public static void findAverage(int[] arr1, int[][] arr2) {
        System.out.println("AVERAGE");
        int arr1Sum = 0;
        for(int k = 0; k < arr1.length; k++) {
            arr1Sum = arr1Sum + arr1[k];
        }

        int arr2Sum = 0;
        for(int i = 0; i < arr2.length; i++) {
            for(int j = 0; j < arr2[0].length; j++) {
                arr2Sum = arr2Sum + arr2[i][j];
            }
        }
        double arr1Average = arr1Sum / arr1.length;
        double arr2Average = arr2Sum / (arr2.length + arr2[0].length);

        System.out.println("arr1 average: " + arr1Average);
        System.out.println("arr2 average: " + arr2Average);
        System.out.println();
    }

    public static void findAddition(int[] arr1) {
        System.out.println("ADDITION");
        int[] arr3 = {10, 10, 20, 5, 100, 2};
        int[] arr4 = new int[arr1.length];
        for(int i = 0; i < arr1.length; i++) {
            arr4[i] = arr1[i] + arr3[i];
        }
        System.out.println("arr4: " + Arrays.toString(arr4));
        System.out.println();

    }

    public static void printOdd(int[] arr1, int[][] arr2) {
        System.out.println("ODD");
        System.out.println("arr1");
        for(int k = 0; k < arr1.length; k++) {
            if(arr1[k] % 2 == 1) {
                System.out.println(arr1[k]);
            }
        }
        System.out.println("arr2");
        for(int i = 0; i < arr2.length; i++) {
            for(int j = 0; j < arr2[0].length; j++) {
                if(arr2[i][j] % 2 == 1) {
                    System.out.println(arr2[i][j]);
                }
            }
        }
        System.out.println();
    }

    public static void sum(int[] arr1, int[][] arr2) {
        System.out.println("SUM");
        int arr1Sum = 0;
        for(int k = 0; k < arr1.length; k++) {
            arr1Sum = arr1Sum + arr1[k];
        }

        int arr2Sum = 0;
        for(int i = 0; i < arr2.length; i++) {
            for(int j = 0; j < arr2[0].length; j++) {
                arr2Sum = arr2Sum + arr2[i][j];
            }
        }
        System.out.println("arr1 sum: " + arr1Sum);
        System.out.println("arr4 sum: " + arr2Sum);
        System.out.println();
    }
}