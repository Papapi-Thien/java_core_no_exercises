package lesson_nine.practice;

import java.util.Arrays;
import java.util.Scanner;

public class TwoDirectionArray {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        /// Mảng 2 chiều thực chất là mảng 1 chiều {x, x, x}
        // từng phần tử x là các mảng 1 chiều
        int[][] arr = {{10, 20, 30}, {40, 50}, {60}};

        System.out.println(Arrays.toString(arr[0]));
        System.out.println(arr[1][1]);
        System.out.println("arr[1] length: " + arr[1].length);
        System.out.println("arr length: " + arr.length);


        /// Duyệt mảng 2 chiều
        // Thử in ra các mảng 1 chiều con
        for (int i = 0; i < arr.length; i++) {
            System.out.println(Arrays.toString(arr[i]));
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            // Duyệt xong mỗi mảng con thì xuống dòng
            System.out.println();
        }


        /// Các thao tác nhập/xuất
        // Bước 1: Nhập vào m hàng
        // (tạo phương thức inputPositive để tránh lặp code)
        // Bước 2: Nhập vào n cột
        // Bước 3: new ra mảng có m hàng n cột
        // Bước 4: tạo phương thức nhập mảng
        // Bước 5: tạo phương thức xuất mảng


        /// Các thao tác nhập/xuất
        // Bước 1: Nhập vào m hàng
        int m = inputPositive("m hàng");

        // Bước 2: Nhập vào n cột
        int n = inputPositive("n cột");

        // Bước 3: new ra mảng có m hàng n cột
        int[][] arr2 = new int[m][n];

        // Bước 4: gọi phương thức nhập mảng
        inputArray(arr2);

        // Bước 5: gọi phương thức xuất mảng
        System.out.println("Mảng 2 chiều:");
        outputArray(arr2);


        /// Các thao tác kiểm tra
        // 1. Có phải mảng toàn chẵn không
        // 2. Tạo ra mảng một chiều X với X[i] là các giá trị lớn nhất
        // trên từng dòng i của ma trận A, in X ra
        // 3. Hoán đổi 2 dòng của ma trận


        /// Các thao tác kiểm tra
        // 1. Có phải mảng toàn chẵn không
        if (isAllEven(arr2)) {
            System.out.println("Mảng toàn chẵn");
        } else {
            System.out.println("Mảng không toàn chẵn");
        }

        // 2. Tạo ra mảng một chiều X với X[i] là các giá trị lớn nhất
        // trên từng dòng i của ma trận A, in X ra
        System.out.println("Mảng các giá trị lớn nhất của từng dòng: " + Arrays.toString(maxValuePerRow(arr2)));

        // 3. Hoán đổi 2 dòng của ma trận
        swap(arr2,1, 2);
        outputArray(arr2);
    }


    // Phương thức nhập số nguyên dương
    public static int inputPositive(String target) {
        int n;
        do {
            System.out.printf("Nhập vào %s: ", target);
            n = scanner.nextInt();

            if (n <= 0) {
                System.out.printf("Bạn cần nhập vào số nguyên dương (%s>0), hãy nhập lại!\n", target);
            }
        } while (n <= 0);

        return n;
    }

    // Bước 4: tạo phương thức nhập mảng
    public static void inputArray(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.printf("Nhập phần tử array[%d][%d]: ", i, j);
                array[i][j] = scanner.nextInt();
            }
            // Duyệt xong mỗi mảng con thì xuống dòng
            System.out.println();
        }
    }

    // Bước 5: tạo phương thức xuất mảng
    public static void outputArray(int[][] array) {
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
            // Duyệt xong mỗi mảng con thì xuống dòng
            System.out.println();
        }
    }

    // 1. Có phải mảng toàn chẵn không
    public static boolean isAllEven(int[][] array) {
        for (int i = 0; i < array.length; i++) {// có thể dùng for-each
            for (int j = 0; j < array[i].length; j++) {// for-each
                if (array[i][j] % 2 != 0) return false;
            }
        }

        return true;
    }

    // 2. Tạo ra mảng một chiều X với X[i] là các giá trị lớn nhất
    public static int[] maxValuePerRow(int[][] array) {
        int[] x = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            int max = array[i][0];
            for (int j = 1; j < array[i].length; j++) {
                if (array[i][j] > max) {
                    max = array[i][j];
                }
            }
            x[i] = max;
        }

        return x;
    }

    // 3. Hoán đổi 2 dòng của ma trận
    public static void swap(int[][] array, int row1, int row2) {
        int[] temp = array[row1];
        array[row1] = array[row2];
        array[row2] = temp;
    }
}
