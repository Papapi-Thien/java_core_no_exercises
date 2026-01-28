package lesson_four.practice;

public class ForLoop {
    public static void main(String[] args) {
        /*
        for: thường được sử dụng khi biết số lần lặp
         */

        // Thực hành: In dãy số 1, 2, 3, ... n (n là số nhập từ bàn phím)
        int n = 5;

        // Cú pháp: for (giá trị khởi tạo; điều kiện lặp; bước lặp) { body }
        for (int i = 0; i < n; i++) {
            System.out.println(i + 1);
        }

        /// Vòng lặp for chạy như thế nào???
        /*
         giá trị khởi tạo: chỉ chạy 1 lần
         sau đó sẽ đi vào điều kiện lặp:
              - nếu đúng => nhảy vào body
              - nếu sai => kết thúc vòng lặp for
         khi còn thỏa điều kiện:
              - thực hiện xong body sẽ quay lên tăng i lên 1 đơn vị để tiếp tục
              - nếu vẫn thỏa i < n thì tiếp tục chạy body
         */

        /// Mô phỏng for
        /*
        i = 0 | 0 < n=5 => true | nhảy vào body: System.out.println(0 + 1 = 1)
        i = 1 | 1 < n=5 => true | nhảy vào body: System.out.println(1 + 1 = 2)
        i = 2 | 2 < n=5 => true | nhảy vào body: System.out.println(2 + 1 = 3)
        i = 3 | 3 < n=5 => true | nhảy vào body: System.out.println(3 + 1 = 4)
        i = 4 | 4 < n=5 => true | nhảy vào body: System.out.println(4 + 1 = 5)
        i = 5 | 5 < n=5 => false => thoát khỏi vòng lặp
         */

        /// Nếu khai báo giá trị khởi tạo int i = 1 thì sao???
        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }

        /// In ra n lần từ hello
        for (int i = 1; i <= n; i++) {
            System.out.println("hello");
        }
    }
}
