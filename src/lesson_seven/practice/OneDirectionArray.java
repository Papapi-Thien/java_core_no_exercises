package lesson_seven.practice;

import java.util.Scanner;

public class OneDirectionArray {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        /// 1. Các thao tác nhập xuất
        // Bước 1: Nhập vào số lượng phần tử (n) của mảng
        // Bước 2: Tạo mảng có n phần tử kiểu int
        // Bước 3: Xây dựng phương thức nhập mảng
        // Bước 4: Xây dựng phương thức xuất mảng

        /// 2. Các thao tác kiểm tra
        /// 2a. Mảng có phải là mảng toàn chẵn?
        // Xây dựng method isAllEven(int[] arr):
        // - duyệt qua toàn bộ mảng
        // - nếu gặp phần tử nào là số lẻ => return false
        // - nếu duyệt hết mảng => return true (tức là ko gặp số lẻ)

        /// 3. Các thao tác tính toán
        /// 3a. Tính tổng số dương lẻ của mảng a

        /// 4. Các thao tác tìm kiếm
        /// 4a. Vị trí đầu tiên của phần tử x trong mảng, nếu không tìm thấy trả về -1
        /// 4b. Vị trí cuối cùng của phần tử x trong mảng, nếu không tìm thấy trả về -1


        // ===== Thực hành =====
        /// 1. Các thao tác nhập xuất
        // Bước 1: Nhập vào số lượng phần tử của mảng

        int n;
        do {
            System.out.print("Nhập vào n: ");
            n = scanner.nextInt();
            if (n <= 0) {
                System.out.println("Bạn cần nhập vào số nguyên dương (n>0), hãy nhập lại!");
            }
        } while (n <= 0);

        // Bước 2: Tạo mảng có n phần tử kiểu int
        int[] arr = new int[n];

        // Bước 3: Gọi phương thức nhập mảng
        inputArray(arr);

        // Bước 4: Xây dựng phương thức xuất mảng
        outputArray(arr);


        /// 2. Các thao tác kiểm tra
        /// 2a. Mảng có phải là mảng toàn chẵn?
        if (isAllEven(arr)) {
            System.out.println("\nMảng toàn chẵn");
        } else {
            System.out.println("\nMảng không toàn chẵn");
        }


        /// 3. Các thao tác tính toán
        /// 3a. Tính tổng số dương lẻ của mảng a
        System.out.println("tổng số dương lẻ của mảng: " + sumOddElement(arr));


        /// 4. Các thao tác tìm kiếm
        /// 4a. Vị trí đầu tiên của phần tử x trong mảng, nếu không tìm thấy trả về -1
        System.out.print("Nhập phần tử x: ");
        int x = scanner.nextInt();
        int firstIndex = firstIndexOf(arr, x);
        if (firstIndex > 0) {
            System.out.printf("Vị trí đầu tiên của phần tử %d là: arr[%d]", x, firstIndexOf(arr, x));

            /// 4b. Vị trí cuối cùng của phần tử x trong mảng, nếu không tìm thấy trả về -1
            System.out.println();
            System.out.printf("Vị trí cuối cùng của phần tử %d là: arr[%d]", x, lastIndexOf(arr, x));
        } else {
            System.out.println("Không tìm thấy phần tử " + x);
        }
    }

    // Bước 3: Xây dựng phương thức nhập mảng
    public static void inputArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.printf("Nhập phần tử arr[%d]: ", i);
            arr[i] = scanner.nextInt();
        }
    }

    // Bước 4: Xây dựng phương thức xuất mảng
    public static void outputArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {// có thể dùng for-each: duyệt qua từng phần tử trong mảng
            System.out.print(arr[i] + " ");
        }
    }

    /// 2. Các thao tác kiểm tra
    /// 2a. Mảng có phải là mảng toàn chẵn?
    // Xây dựng method isAllEven(int[] arr):
    // - duyệt qua toàn bộ mảng
    // - nếu gặp phần tử nào là số lẻ => return false
    // - nếu chạy hết mảng => return true (tức là ko gặp số lẻ)
    public static boolean isAllEven(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) return false;
        }
        return true;
    }

    /// 3. Các thao tác tính toán
    /// 3a. Tính tổng số dương lẻ của mảng a
    public static int sumOddElement(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0 && arr[i] % 2 != 0) {
                sum = sum + arr[i];
            }
        }
        return sum;
    }

    /// 4. Các thao tác tìm kiếm
    /// 4a. Vị trí đầu tiên của phần tử x trong mảng, nếu không tìm thấy trả về -1
    public static int firstIndexOf(int[] arr, int x) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                return i;
            }
        }
        return -1;
    }

    /// 4b. Vị trí cuối cùng của phần tử x trong mảng, nếu không tìm thấy trả về -1
    // cần duyệt từ cuối mảng về đầu mảng
    public static int lastIndexOf(int[] arr, int x) {
        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] == x) {
                return i;
            }
        }
        return -1;
    }
}
