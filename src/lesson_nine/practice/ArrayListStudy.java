package lesson_nine.practice;

import java.util.*;

public class ArrayListStudy {
    /// Thực hành
    // a. Tạo ArrayList có tên a và nhập n phần tử kiểu số nguyên vào a
    // b. In giá trị của các phần tử a
    // c. Đếm số lương phần tử lẻ trong a
    // d. Tính tổng số dương lẻ của a
    // e. Nhập vào phần tử k, tìm xem k có xuất hiện trong a không
    //      - Nếu có, chỉ ra các vị trí của k trong a
    // f. Sắp xếp a theo thứ tự tăng dần
    // g. Đảo ngược thứ tự các phần tử của a
    // h. Xóa các phần tử trong a có giá trị x được nhập vào từ bàn phím
    // i. Chèn 1 phần tử value vào vị trí index bất kỳ (xóa bớt phần tử cuối cùng)
    // j. Tìm giá trị lớn nhất và nhỏ nhất của a

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // a. Tạo ArrayList có tên a và nhập n phần tử kiểu số nguyên vào a
        int n = inputPositive("n");
        ArrayList<Integer> a = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            System.out.printf("Nhập vào phần tử thứ %d: ", i);
            int element = scanner.nextInt();
            a.add(element);
        }

        // b. In giá trị của các phần tử a
        // Cách 1: in trực tiếp ArrayList
        System.out.println("Các phần tử trong danh sách: " + a);

        // Cách 2: Dùng for thường
        System.out.print("Sử dụng vòng lặp for i: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a.get(i) + " ");
        }

        // Cách 3: Dùng for-each
        System.out.print("\nSử dụng vòng lặp foreach: ");
        for (int e : a) {
            System.out.print(e + " ");
        }

        // c. Đếm số lương phần tử lẻ trong a
        System.out.println("\nSố lượng phần tử lẻ: " + soLuongPhanTuLe(a));

        // d. Tính tổng số dương lẻ của a
        System.out.println("Tổng số dương lẻ: " + tongSoDuongLe(a));

        // e. Nhập vào phần tử k, tìm xem k có xuất hiện trong a không
        System.out.println("===== Xem vị trí xuất hiện =====");
        int k = 2;
        ArrayList<Integer> cacViTriIndex = cacViTriXuatHien(a, k);

        if (cacViTriIndex.isEmpty()) {
            System.out.println("Không tìm thấy phần tử k");
        } else {
            System.out.println("Các vị trí xuất hiện: " + cacViTriIndex);
        }

        // f. Sắp xếp a theo thứ tự tăng dần
        Collections.sort(a); // Sử dụng sort() của Collections util
        System.out.println("Danh sách sau khi sắp xếp tăng dần: " + a);

        // g. Đảo ngược thứ tự các phần tử của a
        Collections.reverse(a);
        System.out.println("Danh sách sau khi đảo ngược: " + a);


        // h. Xóa các phần tử trong a có giá trị x được nhập vào từ bàn phím
        System.out.println("===== Xóa phần tử x =====");
        System.out.print("Nhập vào phần tử bạn muốn xóa: ");
        int x = scanner.nextInt();

        // Truyền vào danh sách các phần từ muốn xóa
        // List.of(1, 2, 3)
        a.removeAll(List.of(x));
        System.out.println("Danh sách sau khi xóa phần tử x: " + a);


        // i. Chèn 1 phần tử value vào vị trí index bất kỳ (xóa bớt phần tử cuối cùng)
        System.out.println("===== Chèn phần tử y vào vị trí index =====");
        System.out.print("Nhập vào phần tử y muốn chèn: ");
        int value = scanner.nextInt();

        System.out.print("Nhập vào vị trí index muốn chèn: ");
        int index = scanner.nextInt();

        a.add(index, value);
        a.remove(a.size() - 1);
        System.out.println("Danh sách sau khi chèn và xóa phần tử cuối: " + a);


        // j. Tìm giá trị lớn nhất và nhỏ nhất của a
        Collections.sort(a);
        System.out.println("Giá trị lớn nhất: " + a.getLast());
        System.out.println("Giá trị nhỏ nhất: " + a.getFirst());
    }

    // a. Tạo ArrayList có tên a và nhập n phần tử kiểu số nguyên vào a
    public static int inputPositive(String target) {
        int n;
        do {
            System.out.printf("Nhập vào %s: ", target);
            n = scanner.nextInt();

            if (n <= 0) {
                System.out.printf("Bạn cần nhập vào số nguyên dương (%s>0), hãy nhập lại!\n", target);
            }
        } while (n <= 0);

        return n;
    }

    // c. Đếm số lương phần tử lẻ trong a
    public static int soLuongPhanTuLe(ArrayList<Integer> arrayList) {
        int count = 0;
        for (int element : arrayList) {
            if (element % 2 != 0) {
                count++;
            }
        }
        return count;
    }

    // d. Tính tổng số dương lẻ của a
    public static int tongSoDuongLe(ArrayList<Integer> arrayList) {
        int sum = 0;
        for (int element : arrayList) {
            if (element > 0 && element % 2 != 0) {
                sum += element;
            }
        }
        return sum;
    }

    // e. Nhập vào phần tử k, tìm xem k có xuất hiện trong a không
    public static ArrayList<Integer> cacViTriXuatHien(ArrayList<Integer> arrayList, int k) {
        ArrayList<Integer> indexes = new ArrayList<>();
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i) == k) {
                indexes.add(i);
            }
        }
        return indexes;
    }
}
