package lesson_six.practice;

public class Debug {
    public static void main(String[] args) {
        int a = 2;
        int b = 3;
        // Thực hiện nhiều chức năng ... => làm thay đổi giá trị a và b

        // Cách 1: Kiểm tra a và b trước khi truyền vào method1() => bất tiện
        System.out.println("Line 10: a = " + a);
        System.out.println("Line 11: b = " + b);

        // Cách 2: chạy debug
        // Đặt breakpoint tại dòng muốn chương trình dừng lại
        // ví dụ đặt tại line 6
        int c = method1(a, b);

        for (int i = 1; i <= 100; i++) {
            System.out.println("Vòng lặp thứ " + i);
        }
    }

    public static int method1(int a, int b) {
        System.out.println("Đi vào phương thức method1()");
        return a + b;
    }
}
