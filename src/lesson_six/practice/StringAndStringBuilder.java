package lesson_six.practice;

public class StringAndStringBuilder {
    public static void main(String[] args) {
        String str = "";

        /// String là immutable
        // chạy được, nhưng vì mỗi bước lặp sẽ tạo 1 đối tượng mới
        // => có thể gây lỗi tràn bộ nhớ nếu i lớn
        for (int i = 1; i <= 10; i++) {
            str += i + " ";
        }

        System.out.println(str);


        /// Dùng StringBuilder/StringBuffer để cộng chuỗi trong vòng lặp
        StringBuilder sb = new StringBuilder();

        for (int i = 1; i <= 10; i++) {
            sb.append(i).append(" ");
        }

        System.out.println(sb);


        /// Thực hành: Đảo ngược chuỗi
        // String không có phương thức reverse
        // StringBuilder có phương thức reverse
        String name = "Nguyen Van A";

        // Chuyển String => StringBuilder
        StringBuilder sb1 = new StringBuilder();
        sb1.append(name);
        sb1.reverse();

        // Chuyển StringBuilder => String
        name = sb1.toString();

        System.out.println("Name: " + name);
    }
}
