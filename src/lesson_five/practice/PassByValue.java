package lesson_five.practice;

public class PassByValue {
    // Cách 2
    static int b;

    public static void main(String[] args) {
        int a = 5;
        changeData(a);

        /// Kết quả???
        System.out.println("a=" + a);

        /// Giải thích
        // Khi gọi changeData(a); => truyền a vào method changeData()
        // Trong method(): copy a thành n và thực hiện gán n = 100
        // n được gán lại, nhưng a vẫn không thay đổi gì => gọi là tham trị Pass By Value
        // Trong Java chỉ có tham trị

        /// Vậy để muốn thay đổi a thì sao???
        // Cách 1
        a = changeData2(a);

        System.out.println("Sau khi gọi changeData2() | a=" + a);

        // Cách 2: Sử dụng biến toàn cục bên ngoài main()
        // static int b;
        // b sẽ được sử dụng chung cho tất cả method
        b = 7;
        changeData3();
        System.out.println("b=" + b);
    }

    public static void changeData(int n) {
        n = 100;
    }

    // Cách 1
    public static int changeData2(int n) {
        n = 100;
        return n;
    }

    // Cách 2
    public static void changeData3() {
        b = 100;
    }
}
