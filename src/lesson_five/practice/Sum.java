package lesson_five.practice;

import java.util.Scanner;

public class Sum {
    /*
    Cú pháp method:
    <access modifier> <static/non-static> <return type> <method name> (parameters) {
        // Method body
    }
     */

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập tên: ");
        String ten = scanner.nextLine();

        /// Gọi phương thức đã viết để in ra tên người dùng
        printName(ten); // ten ở đây được gọi là đối số


        /// Tái sử dụng calculateSum(x, y) để tính tổng 3 số???
        int x = 2;
        int y = 3;
        int z = 4;

        int total = calculateSum(x, y);
        total = calculateSum(total, z);
        System.out.println("Tổng: " + total);
    }

    /// Viết phương thức tính tổng 2 số
    // Vị trí viết method ở đâu cũng được, có thể đặt trước hoặc sau main() vẫn được
    // Lưu ý: trong Java, 1 static method chỉ gọi đuợc static method
    public static void printName(String name) { // name được gọi là tham số
        System.out.println("Hello: " + name);;
    }

    /// Method có trả về một kiểu dữ liệu
    // Bắt buộc phải có từ khóa return
    public static int calculateSum(int a, int b) {
        int sum = a + b;
        return sum;
    }
}