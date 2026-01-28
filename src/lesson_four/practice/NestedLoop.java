package lesson_four.practice;

public class NestedLoop {
    public static void main(String[] args) {
        /*
        Vòng lặp lồng nhau: một vòng lặp khác được đặt bên trong vòng lặp
         */

        for (int i = 1; i <= 3; i++) { // vòng lặp cha
            System.out.println("===== Vòng lặp ngoài: " + i + " =====");
            for (int j = 1; j <= 2; j++) { // vòng lặp con
                System.out.println("Vòng lặp trong: " + j);
            }
        }

        /// Khi vòng lặp cha thực hiện 1 bước lặp => vòng lặp con phải lặp lại từ đầu


        // Thực hành: In các hình * sau đây: (chiều dài các cạnh là không cố định)
        /*

         * * * * * *
         * * * * * *
         * * * * * *
         * * * * * *
         * * * * * *

         */
        int hang = 5;
        int cot = 6;

        // Bước 1: thử in 6 chữ cái x trên 1 hàng
//        for (int j = 1; j <= cot; j++) {
//            System.out.print("x");
//        }

        // Bước 2: thay thế "x" bằng "* "
//        for (int j = 1; j <= cot; j++) {
//            System.out.print("* ");
//        }

        // Bước 3: bọc vòng lặp cha bên ngoài để in ra 5 hàng
        // với mỗi hàng (1 bước lặp i) sẽ in ra 6 dấu *
        System.out.println("===== Hình 1 =====");
        for (int i = 1; i <= hang; i++) {
            for (int j = 1; j <= cot; j++) {
                System.out.print("* ");
            }
            System.out.println(); // in xong 1 hàng thì xuống dòng
        }

        /*

         * * * * * *
         *         *
         *         *
         *         *
         * * * * * *

         */
        System.out.println("===== Hình 2 =====");
        for (int m = 1; m <= hang; m++) {
            for (int n = 1; n <= cot; n++) {
                if (m == 1 || m == hang || n == 1 || n == cot) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        /*

         * * * * * *
         *
         *
         *
         * * * * * *

         */
        System.out.println("===== Hình 3 =====");
        for (int k = 1; k <= hang; k++) {
            for (int l = 1; l <= cot; l++) {
                if (k == 1 || k == hang || l == 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

        /*

         *
         * *
         * * *
         * * * *
         * * * * *

         */
        System.out.println("===== Hình 4 =====");
        for (int p = 1; p <= hang; p++) {
            /// Nếu hang > cot trở thành hình gì???
//            for (int q = 1; q <= cot; q++) {
//                if (q <= p) {
//                    System.out.print("* ");
//                }
//            }
            /// Vì đây là tam giác vuông cân => hang = cot
            for (int q = 1; q <= p; q++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
