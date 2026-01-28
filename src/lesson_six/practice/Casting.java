package lesson_six.practice;

public class Casting {
    public static void main(String[] args) {
        /// Ngầm định: Việc chuyển đổi sẽ tự thực hiện bởi compiler
        byte b = 10; // miền giá trị [-128:127]
        short s = b; // java tự thực hiện ép kiểu => không báo lỗi compile
        s += 1000;
        System.out.println(s);

        /// Tường minh: Việc chuyển đổi phải có sự can thiệp của lập trình viên
        int i = 1000;
//        byte b2 = i; // miền giá trị int lớn hơn byte => java không tự ép kiểu => lỗi compile

        // Dev cần phải ép kiểu
        byte b2 = (byte) i; // chấp nhận rủi ro mất mát dữ liệu => dữ liệu sai
        System.out.println("b2=" + b2);
    }
}
