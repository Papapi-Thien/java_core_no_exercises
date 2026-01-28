package lesson_four.practice;

public class WhileLoop {
    public static void main(String[] args) {
        /*
        while: thường được sử dụng khi KHÔNG biết số lần lặp
         */

        // Thực hành: In dãy số 1, 2, 3, ... n (n là số nhập từ bàn phím)
        int n = 5;

        /// Cú pháp: while (điều kiện lặp) { body }
        // giá trị khởi tạo => đưa lên trên while
        // bước lặp => đưa xuống dưới phần body
//        for (int i = 0; i < n; i++) {
//            System.out.println(i + 1);
//        }
        int i = 0;
        while (i < n) {
            System.out.println(i + 1);
            i++;
        }

        /// while (true) : không biết trước số lần lặp n
        int j = 0;
        while (true) {
            j++; // j = 1
            if (j % 2 == 0) { // (j=1; 3) không thỏa
                continue; // bỏ qua bước lặp hiện tại
            }

            if (j % 5 == 0) { // (j=1; 3) không thỏa
                break; // thoát khỏi vòng lặp
            }

            System.out.println(j); // in ra: 1 3
        }
    }
}
