package lesson_six.practice;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class LocalDateTimeStudy {
    public static void main(String[] args) {
        LocalDate localDate = LocalDate.now();
        LocalTime localTime = LocalTime.now();
        LocalDateTime localDateTime = LocalDateTime.now();

        System.out.println(localDate);
        System.out.println(localTime);
        System.out.println(localDateTime);


        /// Các phương thức của LocalDate/LocalTime/LocalDateTime
        LocalDate currentDate = LocalDate.now();

        // plusYears
        LocalDate localDate1 = currentDate.plusYears(-10);
        System.out.println(localDate1);

        // withYear: chỉ thay đổi năm và giữ nguyên các giá trị còn lại (tháng, ngày)
        LocalDate localDate2 = currentDate.withYear(2026);
        System.out.println(localDate2);

        // getYear/getMonth/getDayOfYear, ...
        System.out.println(localDate1.getYear());
        System.out.println(localDate1.getMonth());
        System.out.println(localDate1.getDayOfYear());
        System.out.println(localDate1.getDayOfMonth());
        System.out.println(localDate1.getDayOfWeek());

        // isAfter/isBefore
        System.out.println(localDate2.isAfter(localDate1));
        System.out.println(localDate2.isBefore(localDate1));


        /// Chuyển từ String => LocalDate
        String strDate = "14/02/2030"; // Người dùng nhập vào
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate localDate3 = LocalDate.parse(strDate, formatter);

        System.out.println(localDate3);
        System.out.println(localDate3.getDayOfYear());
        System.out.println(localDate3.getDayOfMonth());
        System.out.println(localDate3.getDayOfWeek());

        /// Chuyển từ String => LocalDate
        String strDate2 = LocalDate.now().format(formatter);
        System.out.println("strDate2: " + strDate2);
    }
}
