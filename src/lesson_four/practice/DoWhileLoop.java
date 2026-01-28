package lesson_four.practice;

import java.util.Scanner;

public class DoWhileLoop {
    public static void main(String[] args) {
        /*
        while: lặp ít nhất một lần
         */

        // Thực hành: In dãy số 1, 2, 3, ... n (n là số nhập từ bàn phím)
        int n = 5;

        /// Cú pháp: do {body} while (điều kiện lặp)
        // giá trị khởi tạo => đưa lên trên while
        // bước lặp => đưa xuống dưới phần body
        int i = 0;
//        while (i < n) {
//            System.out.println(i + 1);
//            i++;
//        }
        do {
            System.out.println(i + 1);
            i++;
        } while (i < n);

        /// Dù while (fasle) => vẫn thực hiện do {} một lần

        /// Kiểm tra dữ liệu đầu vào người dùng
        // Yêu cầu nhập vào số nguyên dương
        Scanner scanner = new Scanner(System.in);

        int x;

        do {
            System.out.print("Nhập vào x = ");
            x = scanner.nextInt();

            if (x < 0) {
                System.out.println("Bạn cần nhập vào số nguyên dương (x>0), xin nhập lại!");
            }
        } while (x < 0);

        System.out.println("x = " + x);
    }
}
