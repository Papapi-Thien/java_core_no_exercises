# Bài tập 1: Câu lệnh điều kiện và rẽ nhánh

> **Đề bài:**
> Bài tập chương câu lệnh điều kiện và rẽ nhánh: <br>
> a. Viết phương thức đổi một ký tự hoa sang ký tự thường <br>
> b. Viết phương thức giải phương trình bậc nhất <br>
> c. Viết phương thức giải phương trình bậc hai <br>
> d. Viết phương thức trả về giá trị nhỏ nhất của 4 số nguyên

### Hướng dẫn các bước thực hiện

* a. Viết phương thức đổi một ký tự hoa sang ký tự thường
  * Tên phương thức: `toLowerCase`
  * Kiểu trả về: `char` (Trả về ký tự đã chuyển thành ký tự thường)
  * Tham số: Một tham số kiểu `char` (Nhận vào ký tự muốn chuyển thành chữ thường)
* b. Viết phương thức giải phương trình bậc nhất
  * Tên phương thức: `levelOne`
  * Kiểu trả về: `void` (in trực tiếp ở trong phương thức nên không cần trả về dữ liệu)
  * Tham số: Hai tham số kiểu `double` tương ứng với hai hệ số của phương trình bậc nhất
* c. Viết phương thức giải phương trình bậc hai
  * Tên phương thức: `levelTwo`
  * Kiểu trả về: `void` (in trực tiếp ở trong phương thức nên không cần trả về dữ liệu)
  * Tham số: Ba tham số kiểu `double` tương ứng với ba hệ số của phương trình bậc hai
* d. Viết phương thức trả về giá trị nhỏ nhất của 4 số nguyên
  * Tên phương thức: `min`
  * Kiểu trả về: `int` (Trả về giá trị nhỏ nhất của 4 số nguyên)
  * Tham số: Bốn tham số kiểu `int` để nhận vào bốn số kiểu `int`

---

# Bài tập 2: Bài tập chương câu lệnh lặp #1

> **Đề bài:**
> Bài tập chương Câu lệnh lặp. Phương thức nhận vào một số nguyên dương n và thực hiện: <br>
> a. Trả về số đảo của số đó <br>
> b. Có phải là số đối xứng (Trả về `True`/`False`) <br>
> c. Có phải là số chính phương <br>
> d. Có phải là số nguyên tố <br>
> e. Tổng các chữ số lẻ <br>
> f. Tổng các chữ số nguyên tố <br>
> g. Tổng các chữ số chính phương

### Hướng dẫn các bước thực hiện

* a. Trả về số đảo của số đó
  * Tên phương thức: `reversedNumber`
  * Kiểu trả về: `int` (Trả về số đảo)
  * Tham số: Một tham số kiểu `int` (Nhận vào số muốn đảo)
* b. Có phải là số đối xứng (Trả về `True`/`False`)
  * Tên phương thức: `isSymmetricalNumber`
  * Kiểu trả về: `boolean` (`true` là số đối xứng, `false` là số không đối xứng)
  * Tham số: Một tham số kiểu `int` (Nhận vào số muốn kiểm tra đối xứng)
* c. Có phải là số chính phương
  * Tên phương thức: `isSquareNumber`
  * Kiểu trả về: `boolean` (`true` là số chính phương, `false` là số không chính phương)
  * Tham số: Một tham số kiểu `int` (Nhận vào số muốn kiểm tra đối xứng)
* d. Có phải là số nguyên tố
  * Tên phương thức: `isPrimeNumber`
  * Kiểu trả về: `boolean`
  * Tham số: Một tham số kiểu `int`
* e. Tổng các chữ số lẻ
  * Tên phương thức: `calculateTotalOddDigits`
  * Kiểu trả về: `int` (Tổng các chữ số lẻ)
  * Tham số: Một tham số kiểu `int` (Số muốn tính tổng các chữ số lẻ)
* f. Tổng các chữ số nguyên tố
  * Tên phương thức: `calculateTotalPrimeDigits`
  * Kiểu trả về: `int` (Tổng các chữ số nguyên tố)
  * Tham số: Một tham số kiểu `int` (Số muốn tính tổng các chữ số nguyên tố)
* g. Tổng các chữ số chính phương
  * Tên phương thức: `calculateTotalSquareDigits`
  * Kiểu trả về: `int` (Tổng các chữ số chính phương)
  * Tham số: Một tham số kiểu `int` (Số muốn tính tổng các chữ số chính phương)

---

# Bài tập 3: Bài tập chương câu lệnh lặp #2

> **Đề bài:**
> Bài tập chương Câu lệnh lặp. Phương thức nhận vào một số nguyên dương n và thực hiện: <br>
> a. `S = 1 + 2 + ... + n` <br>
> b. `S = 1^2 + 2^2 + ... + n^2` <br>
> c. `S = 1 + 1/2 + … + 1/n` <br>
> d. `S = 1 * 2 * … * n` <br>
> e. `S = 1! + 2! + … + n!` <br>

> **Yêu cầu**:
> * Đừng in ra kết quả ngay trong phương thức tính toán, mà nên trả về kết quả đó và sử dụng phương thức main để in ra kết quả. Điều này giúp tái sử dụng code một cách hiệu quả hơn

### Hướng dẫn các bước thực hiện

* a. `S = 1 + 2 + ... + n`
  * Viết phương thức nhận vào một số nguyên dương `n`, sau đó sử dụng một vòng lặp for từ 1 đến `n` để tính tổng
  * Phương thức này sẽ trả về tổng
* b. `S = 1^2 + 2^2 + ... + n^2`
  * Tương tự như trên, nhưng trước khi cộng mỗi giá trị vào tổng, hãy bình phương nó
  * Phương thức sẽ trả về tổng các số bình phương
* c. `S = 1 + 1/2 + ... + 1/n`
  * Viết phương thức nhận vào một số nguyên dương `n`, sau đó sử dụng một vòng lặp `for` từ 1 đến `n` để tính tổng nghịch đảo của các số từ 1 đến `n`
  * Phương thức này sẽ trả về tổng
* d. `S = 1 * 2 * ... * n`
  * Viết phương thức nhận vào một số nguyên dương `n`, sau đó sử dụng một vòng lặp `for` từ 1 đến n để tính tích của các số từ 1 đến `n`
  * Phương thức này sẽ trả về tích
* e. `S = 1! + 2! + ... + n!`
  * Viết phương thức khác nhận vào một số nguyên dương `n`, sử dụng một vòng lặp `for` từ 1 đến `n` để tính tổng giai thừa của các số từ 1 đến `n`
  * Phương thức này sẽ trả về tổng

---

# Bài tập 4: Tìm ước số chung lớn nhất (USCLN)

> **Đề bài:**
> Phương thức trả về USCLN của 2 số nguyên

### Hướng dẫn các bước thực hiện

* Bước 1: Nhập vào hai số nguyên dương `a` và `b` từ bàn phím
* Bước 2: Xây dựng phương thức tìm USCLN của `a` và `b`
  * Nếu `max` (số lớn hơn trong `a` và `b`) chia hết cho `min` (số nhỏ hơn trong `a` và `b`), thì USCLN chính là `min`
  * Ngược lại, ta kiểm tra từ `min/2` ngược lên về 1 (`i` bắt đầu từ `min/2`). Nếu `i` là ước số chung của cả `a` và `b`, thì i là USCLN
* Bước 3: In ra màn hình console USCLN của `a` và `b`

---

# Bài tập 5: In ra n phần tử của dãy Fibonacy

> **Đề bài:**
> Phương thức in ra `n` phần tử của dãy Fibonacy

### Hướng dẫn các bước thực hiện

* Bước 1: Nhập vào một số nguyên `n` từ bàn phím
* Bước 2: Xây dựng phương thức in `n` phần tử của dãy Fibonacci
* Bước 3: In ra màn hình console `n` phần tử của dãy Fibonacci

---

# Bài tập 6: Nhập và in thông tin của một nhân viên

> **Đề bài:**
> Viết chương trình nhập thông tin của một nhân viên trong công ty. Thông tin cần nhập vào bao gồm: họ tên, tuổi, giới tính, mức lương cơ bản, điểm trung bình tốt nghiệp đại học (theo thang điểm 10). Sau khi nhập xong thì in thông tin đã nhập ra

### Hướng dẫn các bước thực hiện

* Bước 1: Định nghĩa 5 biến toàn cục để lưu trữ thông tin của nhân viên. Các biến này phải được khai báo như `static` để có thể được sử dụng trong các phương thức `static` khác
* Bước 2: Viết một phương thức `static` để nhận thông tin của nhân viên. Phương thức này sẽ sử dụng `Scanner` để nhận đầu vào từ người dùng và gán các giá trị đó cho các biến toàn cục
* Bước 3: Viết một phương thức `static` khác để in thông tin của nhân viên. Phương thức này sẽ sử dụng `System.out.println` để in các giá trị của các biến toàn cục
* Bước 4: Trong phương thức `main`, gọi phương thức nhập thông tin và sau đó gọi phương thức in thông tin

---
# Bài tập 7: Nhập và in thông tin của `n` nhân viên

> **Đề bài:**
> * Viết chương trình nhập thông tin của `n` nhân viên trong công ty (`n` nhập vào từ bàn phím, `n <= 5`) <br>
> * Thông tin cần nhập tương tự ở câu trên
> * Sau khi nhập xong thì in thông tin đã nhập ra

> **Lưu ý**:
> * In ra `n` nhân viên cùng lúc, không phải nhập nhân viên nào in nhân viên đó ra luôn

### Hướng dẫn các bước thực hiện

* Bước 1: Định nghĩa 25 biến toàn cục để lưu trữ thông tin của tối đa 5 nhân viên. Các biến này phải được khai báo `static` để có thể được sử dụng trong các phương thức `static` khác
* Bước 2: Viết 5 phương thức `static` để nhận thông tin của từng nhân viên. Mỗi phương thức sẽ sử dụng `Scanner` để nhận đầu vào từ người dùng và gán các giá trị đó cho các biến tương ứng
* Bước 3: Viết 5 phương thức `static` khác để in thông tin của từng nhân viên. Mỗi phương thức sẽ sử dụng `System.out.println` để in các giá trị của các biến tương ứng
* Bước 4: Trong phương thức `main`, viết cấu trúc `switch-case` để gọi các phương thức nhập và xuất thông tin tương ứng với số nhân viên
  * Ví dụ: nếu người dùng nhập số nhân viên là 1, thì chỉ gọi phương thức nhập và xuất thông tin cho nhân viên 1
  * Nếu số nhân viên là 2, thì gọi các phương thức cho nhân viên 1 và 2, và cứ tiếp tục như vậy

---
