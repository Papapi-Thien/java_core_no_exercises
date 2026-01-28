# Bài tập 1: Xử lý chuỗi trong Java

> **Đề bài:**
> Cho chuỗi `String str = "Hello World"` <br>
> a. Lấy ra chữ World <br>
> b. Thay o thành f <br>
> c. Đếm xem có bao nhiêu chữ l <br>
> d. Cho biết vị trí xuất hiện đầu tiên và cuối cùng của chữ l <br>
> e. Xóa hết space giữa chừng, đầu tiên và cuối cùng <br>
> f. Xóa hết space đầu tiên và cuối cùng (không được xóa space giữa chừng) <br>
> g. Đảo chuỗi thành dlroW olleH <br>
> h. Cho chuỗi "SQC". Hãy tạo thành chuỗi "SQC Hello World" <br>
> i. Đổi toàn bộ kí tự của S sang chữ Hoa <br>
> k. Đổi toàn bộ kí tự của S sang chữ thường <br>
> l. Trích ra chuỗi con của S từ kí tự thứ n đến thứ m của S (n, m nhập từ bàn phím)

### Hướng dẫn các bước thực hiện

* a. Lấy ra chữ "World":
  * Sử dụng phương thức `substring()` để lấy ra phần chuỗi mong muốn
* b. Thay 'o' thành 'f':
  * Sử dụng phương thức `replace()` để thay thế tất cả các ký tự 'o' trong chuỗi thành 'f'
* c. Đếm xem có bao nhiêu chữ 'l':
  * Sử dụng một vòng lặp `for` để duyệt qua từng ký tự của chuỗi và đếm số lượng ký tự 'l'
* d. Cho biết vị trí xuất hiện đầu tiên và cuối cùng của chữ 'l':
  * Sử dụng phương thức `indexOf()` và `lastIndexOf()` để lấy ra vị trí đầu tiên và cuối cùng của ký tự 'l' trong chuỗi
* e. Xóa hết space giữa chừng, đầu tiên và cuối cùng:
  * Sử dụng phương thức `replace()` để thay thế tất cả ký tự space (' ') bằng chuỗi rỗng ("")
* f. Xóa hết space đầu tiên và cuối cùng (không được xóa space giữa chừng):
  * Sử dụng phương thức `trim()` để loại bỏ các ký tự space ở đầu và cuối chuỗi
* g. Đảo chuỗi thành "dlroW olleH":
  * Chuyển biến `str` từ `String` sang `StringBuilder` hoặc `StringBuffer`
  * Sử dụng phương thức `reverse()` của `StringBuilder` hoặc `StringBuffer`
  * Sau đó sử dụng toString() để chuyển `StringBuilder` hoặc `StringBuffer` về lại `String`
* h. Tạo thành chuỗi "SQC Hello World":
  * Có thể sử dụng phương thức `concat()` hoặc toán tử `+` để nối chuỗi
* i. Đổi toàn bộ kí tự của S sang chữ Hoa:
  * Sử dụng phương thức `toUpperCase()`
* k. Đổi toàn bộ kí tự của S sang chữ thường:
  * Sử dụng phương thức `toLowerCase()`
* l. Trích ra chuỗi con của S từ kí tự thứ n đến thứ m của S (n, m nhập từ bàn phím):
  * Sử dụng phương thức `substring(n, m)`

---

# Bài tập 2: Chuyển đổi kiểu dữ liệu

> **Đề bài:**
> Thực hiện các việc chuyển đổi sau: <br>
> a. Chuyển đổi `String` thành `int` <br>
> b. Chuyển đổi `int` thành `String` <br>
> c. Chuyển đổi `String` thành `long` <br>
> d. Chuyển đổi `long` thành `String` <br>
> e. Chuyển đổi `String` thành `float` <br>
> f. Chuyển đổi `float` thành `String` <br>
> g. Chuyển đổi `String` thành `double` <br>
> h. Chuyển đổi `double` thành `String` <br>
> i. Chuyển đổi `String` thành `short` <br>
> k. Chuyển đổi `short` thành `String` <br>

### Hướng dẫn các bước thực hiện

* a. Chuyển đổi `String` thành `int`:
    * Sử dụng phương thức `Integer.parseInt(String s)` hoặc `Integer.valueOf(String s)`
* b. Chuyển đổi `int` thành `String`:
    * Sử dụng phương thức `String.valueOf(int i)` hoặc `Integer.toString(int i)`
* c. Chuyển đổi `String` thành `long`:
    * Sử dụng phương thức `Long.parseLong(String s)` hoặc `Long.valueOf(String s)`
* d. Chuyển đổi `long` thành `String`:
    * Sử dụng phương thức `String.valueOf(long l)` hoặc `Long.toString(long l)`
* e. Chuyển đổi `String` thành `float`:
    * Sử dụng phương thức `Float.parseFloat(String s)` hoặc `Float.valueOf(String s)`
* f. Chuyển đổi `float` thành `String`:
    * Sử dụng phương thức `String.valueOf(float f)` hoặc `Float.toString(float f)`
* g. Chuyển đổi `String` thành `double`:
    * Sử dụng phương thức `Double.parseDouble(String s)` hoặc `Double.valueOf(String s)`
* h. Chuyển đổi `double` thành `String`:
    * Sử dụng phương thức `String.valueOf(double d)` hoặc `Double.toString(double d)`
* i. Chuyển đổi `String` thành `short`:
    * Sử dụng phương thức `Short.parseShort(String s)` hoặc `Short.valueOf(String s)`
* k. Chuyển đổi `short` thành `String`:
    * Sử dụng phương thức `String.valueOf(short s)` hoặc `Short.toString(short s)`

---

# Bài tập 3: So sánh hai chuỗi

> **Đề bài:**
> Cho 2 chuỗi (String) a và b nhập vào từ bàn phím. Hãy so sánh chuỗi nào lớn hơn

### Hướng dẫn các bước thực hiện

* Bước 1: Nhập vào hai chuỗi a và b từ bàn phím, sử dụng lớp Scanner trong Java để đọc dữ liệu từ bàn phím
* Bước 2: So sánh hai chuỗi, có thể sử dụng phương thức `compareTo()` của lớp String để so sánh hai chuỗi. Phương thức này so sánh hai chuỗi dựa trên thứ tự từ điển (lexicographic order):
  * Nếu a và b giống nhau, phương thức sẽ trả về 0 => in ra `a = b`
  * Nếu a đứng trước b trong thứ tự từ điển, phương thức sẽ trả về một số âm => in ra `a < b`
  * Nếu a đứng sau b trong thứ tự từ điển, phương thức sẽ trả về một số dương => in ra `a > b`

> **Lưu ý**
> * Bài tập "So sánh hai chuỗi" này sử dụng thuật toán so sánh dựa trên thứ tự alphabet, phổ biến trong các ứng dụng thực tế như sắp xếp danh bạ điện thoại, sắp xếp từ điển, hoặc bất kỳ ứng dụng nào yêu cầu sắp xếp theo thứ tự chữ cái.

---

# Bài tập 4: Sử dụng và hiểu String, StringBuffer và StringBuilder

> **Đề bài:**
> * a. Cho chuỗi "Hello World"
>   * Lấy ra chữ World bằng cách dùng `StringBuffer` và `StringBuilder`
> * b. Cho chuỗi "Hello World"
>   * Thay o thành f bằng cách dùng `StringBuffer` và `StringBuilder`
> * c. Cho chuỗi "Hello" và chuỗi “World”
>   * Nối 2 chuỗi này bằng cách dùng `String`, `StringBuffer` và `StringBuilder`

### Hướng dẫn các bước thực hiện

* a. Tạo một `StringBuffer` và `StringBuilder` với chuỗi "Hello World". Sử dụng phương thức `substring()` để lấy chuỗi "World"
* b. Sử dụng phương thức `replace()` của `StringBuffer` và `StringBuilder` để thay thế tất cả các ký tự 'o' trong chuỗi "Hello World" bằng 'f'
* c. Tạo một `String`, `StringBuffer` và `StringBuilder` với chuỗi "Hello". Sử dụng phương thức `append()` của `StringBuffer` và `StringBuilder`, và phương thức `concat()` hoặc toán tử `+` của `String` để nối với chuỗi "World"

---


# Bài tập 5: Chuyển đổi và thao tác với kiểu dữ liệu ngày tháng

> **Đề bài:**
> * a. Chuyển chuỗi "02/28/2025" sang kiểu `LocalDate`
> * b. Chuyển ngày hiện tại (của hệ thống) đang ở kiểu `LocalDate` sang kiểu `String` theo định dạng `dd/MM/yyyy` và hiển thị ra màn hình
> * c. Lấy ngày, tháng, năm, giờ, phút, giây hiện tại của hệ thống
> * d. Hãy cho biết cách đây 1000 ngày (tính từ ngày hiện tại) là ngày tháng năm nào?
> * e. Hãy nhập vào 1 `String` có định dạng là `dd/MM/yyyy`. Sau đó, nhập vào số tự nhiên `n`. Hãy in ra ngày đứng sau ngày đã nhập `n` ngày

### Hướng dẫn các bước thực hiện

* a. Tạo một `DateTimeFormatter` với định dạng "MM/dd/yyyy"
  * Sử dụng phương thức `parse()` để chuyển chuỗi "02/28/2025" thành đối tượng `LocalDate`
* b. Tạo một đối tượng `LocalDate` hiện tại bằng cách sử dụng `LocalDate.now()`
  * Tạo một `DateTimeFormatter` với định dạng "dd/MM/yyyy"
  * Sử dụng phương thức `format()` để chuyển đối tượng `LocalDate` thành chuỗi và in nó ra màn hình
* c. Tạo một đối tượng `LocalDateTime` hiện tại bằng cách sử dụng `LocalDateTime.now()`
  * Sử dụng các phương thức `getDayOfMonth()`, `getMonthValue()`, `getYear()`, `getHour()`, `getMinute()` và `getSecond()` để lấy ngày, tháng, năm, giờ, phút và giây hiện tại
* d. Tạo một đối tượng `LocalDate` hiện tại và trừ đi 1000 ngày bằng cách sử dụng phương thức `minusDays(1000)`
* e. Nhập vào một chuỗi có định dạng "dd/MM/yyyy" và một số tự nhiên `n`
  * Chuyển chuỗi thành một đối tượng `LocalDate` và thêm vào nó `n` ngày bằng cách sử dụng phương thức `plusDays(n)`
  * In ra ngày sau `n` ngày

---

