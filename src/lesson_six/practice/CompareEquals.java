package lesson_six.practice;

public class CompareEquals {
    public static void main(String[] args) {
        String str1 = "Nguyen Van A";
        String str2 = "Nguyen Van A";
        String str3 = new String("Nguyen Van A");

        System.out.println(str1 == str2); // so sánh == là so sánh giá trị
        System.out.println(str1.equals(str2)); // equals() là so sánh nội dung của chuỗi

        System.out.println(str1 == str3);
        System.out.println(str1.equals(str3));
    }
}
