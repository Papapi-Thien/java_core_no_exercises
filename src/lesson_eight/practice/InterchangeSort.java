package lesson_eight.practice;

public class InterchangeSort {
    public static void main(String[] args) {
        int[] arr = {12, 2, 8, 5, 1, 6, 4, 15};
        interchangeSort(arr);
        outputArray(arr);
    }

    /// Thuật toán sắp xếp đổi chỗ trực tiếp
    public static void interchangeSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
    }


    public static void outputArray(int[] arr) {
        for (int element : arr) {
            System.out.print(element + " ");
        }
    }
}
