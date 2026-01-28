package lesson_six.practice;

public class StringStudy {
    public static void main(String[] args) {
        String s = "Hello";

        // equals() / equalsIgnoreCase(): Kiểm tra hai chuỗi giống nhau không
        System.out.println("equals: " + s.equals("hello")); // false
        System.out.println("equalsIgnoreCase: " + s.equalsIgnoreCase("hello")); // true

        // length(): Trả về chiều dài chuỗi
        System.out.println("length: " + s.length()); // 5

        // concat(): Nối hai chuỗi thành một chuỗi mới (giống với +)
        System.out.println("concat: " + s.concat(" World")); // Hello World
        System.out.println(s + " World"); // Hello World

        // charAt(int index): Trả về ký tự tại vị trí index trong chuỗi
        char c = s.charAt(2); // 'l'
        System.out.println("charAt: " + c);

        // replace() / replaceAll(): Thay thế
        System.out.println("replace: " + s.replace("l", "d")); // Heddo

        // substring(): Trích xuất chuỗi con
        System.out.println("substring từ beginIndex đến trước endIndex: " + s.substring(0, 4)); // 'Hell'
        System.out.println("substring từ beginIndex đến hết chuỗi: " + s.substring(3)); // 'lo'

        // toLowerCase() / toUpperCase(): Thường / Hoa
        System.out.println("toLowerCase: " + s.toLowerCase()); // hello
        System.out.println("toUpperCase: " + s.toUpperCase()); // HELLO

        // trim(): Ngắt bỏ khoảng trắng ở đầu và cuối chuỗi
        System.out.println("trim: " + "  Hello   ".trim()); // 'Hello'

        // split(String regex): Cắt chuỗi thành mảng con
        String str = "Hạnh,Hoài,Hoa";
        String[] names = str.split(","); // ["Hạnh", "Hoài", "Hoa"]
        for (int i = 0; i < names.length; i++) {
            System.out.println("split: tên " + (i + 1) + ": " + names[i]);
        }


        /// String.format()
        int a = 2;
        int b = 3;

        // 2 + 3 = 5
        String s1 = a + " + " + b + " = " + (a + b);
        String s2 = String.format("%d + %d = %d", a, b, (a + b));
        System.out.println("String.format: " + s2);
    }
}
