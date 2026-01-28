package lesson_eight.practice;

import java.util.Arrays;

public class AddElementToArray {
    public static void main(String[] args) {
        int[] arr = {10, 30, 20};
        arr = addLastElement(arr, 40);

//        InterchangeSort.outputArray(arr);

        // Có thể sử dụng method toString() của lớp Array
        // để chuyển mảng thành chuỗi String
        System.out.println(Arrays.toString(arr));

        arr = addElement(arr, 2, 90);
        System.out.println(Arrays.toString(arr));
    }

    /// Thêm phần tử k vào cuối mảng
    public static int[] addLastElement(int[] arr, int k) {
        // Bước 1: tạo mảng mới có số phần tử lớn hơn 1
        int[] newArr = new int[arr.length + 1];

        // Bước 2: trút toàn bộ phần tử của mảng cũ sang mảng mới
        for (int i = 0; i < arr.length; i++) {
            newArr[i] = arr[i];
        }

        // Bước 3: gán k vào phần tử cuối của mảng mới
        newArr[newArr.length - 1] = k;

        return newArr;
    }

    /// Thêm phần tử k vào vị trí bất kỳ
    public static int[] addElement(int[] arr, int index, int k) {
        // Bước 1: tạo mảng mới có số phần tử lớn hơn 1
        int[] newArr = new int[arr.length + 1];

        // Bước 2: copy phần tử của mảng cũ sang mảng mới
        // chiến thuật copy dựa vào index
        for (int i = 0; i < newArr.length; i++) {
            if (i < index) {
                newArr[i] = arr[i];
            } else if (i == index) {
                // Bước 3: gán k vào vị trí index
                newArr[i] = k;
            } else {
                // các phần tử sau index, mảng cũ lùi 1 vị trí
                newArr[i] = arr[i - 1];
            }
        }

        return newArr;
    }
}
