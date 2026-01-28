# Bài tập 1: In dãy số lẻ từ 1 đến n

> **Đề bài:**
> In dãy số 1, 3, 5, 7, 9, ... n (n là số nhập vào từ bàn phím)

### Hướng dẫn các bước thực hiện

#### Cách 1:

* Bước 1: Sử dụng `do-while` để yêu cầu nhập vào một số nguyên dương n từ bàn phím
* Bước 2: Sử dụng vòng lặp `for` để lặp từ 1 đến n, biến lặp `i` sẽ chạy từ 1 đến n
* Bước 3: Trong mỗi lần lặp, kiểm tra xem giá trị hiện tại của `i` có phải là số lẻ không bằng cách dùng phép chia dư cho 2
  * Nếu `i % 2` không bằng 0, thì `i` là số lẻ
* Bước 4: Nếu `i` là số lẻ, in ra giá trị của `i`

#### Cách 2:

Thay vì bước lặp tăng 1 (`i++`), thì hãy cho bước lặp tăng 2 đơn vị (`i += 2`), lúc này không cần kiểm tra `i` lẻ

---

# Bài tập 2: In dãy số chẵn từ 2 đến n với giá trị dương, âm xen kẽ

> **Đề bài:**
> In dãy số 2, -4, 6, -8, 10, ... n (n là số nhập vào từ bàn phím)

### Hướng dẫn các bước thực hiện

* Bước 1: Sử dụng `do-while` để yêu cầu nhập vào một số nguyên dương n từ bàn phím
* Bước 2: Sử dụng vòng lặp `for` để lặp từ 2 đến n với bước nhảy là 2 
  * Biến lặp `i` sẽ chạy từ 2 đến n với bước nhảy là 2
* Bước 3: Kiểm tra thêm điều kiện `i % 4 == 0`
  * Nếu đúng thì in ra `-i`
  * Ngược lại in ra `i`

---

# Bài tập 3: In dãy số chẵn từ 2 đến n với giá trị dương, âm xen kẽ mỗi 3 số

> **Đề bài:**
> In dãy số 2, 4, -6, 8, 10, -12, ... n (bằng 2 cách khác nhau) (n là số nhập vào từ bàn phím)

### Hướng dẫn các bước thực hiện

#### Cách 1:

* Bước 1: Sử dụng `do-while` để yêu cầu nhập vào một số nguyên dương n từ bàn phím
* Bước 2: Sử dụng vòng lặp `for` để lặp từ 2 đến n với bước nhảy là 2
* Bước 3: Kiểm tra thêm điều kiện `i % 6 == 0`
    * Nếu đúng thì in ra `-i`
    * Ngược lại in ra `i`

#### Cách 2:

* Bước 1: Sử dụng `do-while` để yêu cầu nhập vào một số nguyên dương n từ bàn phím
* Bước 2: Khai báo biến `distance` để lưu khoảng cách cố định là 3 và biến `count` để đếm từ 0 cho đến 3
* Bước 3: Sử dụng vòng lặp for để lặp từ 2 đến n với bước nhảy là 2
* Bước 4: Trong mỗi lần lặp, tăng biến `count` lên 1
* Bước 5: Kiểm tra giá trị của `count`
  * Nếu `count` đạt giá trị 3, in ra `-i` và đặt lại `count` về 0 để bắt đầu đếm lại
  * Ngược lại, in ra `i`

---

# Bài tập 4: In dãy số chẵn từ 2 đến 2n 

> **Đề bài:**
> In dãy số 2, 4, 6, 8, 10, ... 2n (n là số nhập vào từ bàn phím)

### Hướng dẫn các bước thực hiện

* Bước 1: Sử dụng `do-while` để yêu cầu nhập vào một số nguyên dương n từ bàn phím
* Bước 2: Sử dụng vòng lặp `for` để lặp từ 2 đến 2n với bước nhảy là 2
* Bước 3: Trong mỗi lần lặp, in ra giá trị hiện tại của biến lặp `i`

---

# Bài tập 5: In dãy số 2, -4, 6, 8, -10, 12, 14, 16, -18, ..., n

> **Đề bài:**
> In dãy số 2, -4, 6, 8, -10, 12, 14, 16, -18, ..., n (n là số nhập vào từ bàn phím)

### Hướng dẫn các bước thực hiện

* Bước 1: Sử dụng `do-while` để yêu cầu nhập vào một số nguyên dương n từ bàn phím
* Bước 2: Tạo một biến đếm và một biến khoảng cách
  * Đặt giá trị khởi tạo cho biến đếm là 0 và biến khoảng cách là 1
* Bước 3: Sử dụng vòng lặp `for` để lặp từ 2 đến n với bước nhảy là 2
* Bước 4: Trong mỗi lần lặp, kiểm tra xem biến đếm có bằng biến khoảng cách không
  * Nếu bằng, in ra giá trị âm của biến lặp `-i`, đặt biến đếm về 0 và tăng giá trị biến khoảng cách lên 1
  * Ngược lại, in ra giá trị dương của biến lặp `i` và tăng biến đếm lên 1

---

# Bài tập 6(*): In dãy số Fibonacci đến n

> **Đề bài:**
> In dãy số 1, 2, 3, 5, 8, 13, ... n (n là số nhập vào từ bàn phím)

Fibonacci là một chuỗi các số bắt đầu từ 0, 1 với quy luật số phía sau là tổng của 2 số đứng liền trước

### Hướng dẫn các bước thực hiện

* Bước 1: Sử dụng `do-while` để yêu cầu nhập vào một số nguyên dương n từ bàn phím
* Bước 2: Khởi tạo ba biến số nguyên `f1`, `f2` và `fn` với giá trị ban đầu là 0, 1 và 1
* Bước 3: Sử dụng một vòng lặp `while` để kiểm tra điều kiện `fn <= n`, trong mỗi lần lặp:
  * In giá trị của `fn`
  * Cập nhật giá trị của `f1` và `f2` sao cho `f1 = f2` và `f2 = fn`
  * Tính giá trị mới của `fn` bằng cách cộng `f1` và `f2` lại với nhau
* Bước 4: Kết thúc chương trình khi `fn > n`

---

# Bài tập 7: In dãy số 1, 3, 7, 15, 31, ... n

> **Đề bài:**
> In dãy số 1, 3, 7, 15, 31, ... n (n là số nhập vào từ bàn phím)

### Hướng dẫn các bước thực hiện

* Bước 1: Sử dụng `do-while` để yêu cầu nhập vào một số nguyên dương n từ bàn phím
* Bước 2: Đặt biến `a` với giá trị khởi tạo là 1
* Bước 3: Sử dụng vòng lặp `while`, kiểm tra điều kiện `a <= n`
* Bước 4: Trong mỗi lần lặp, in ra giá trị của `a`, sau đó cập nhật `a` theo quy luật của dãy số (`a = 2 * a + 1`)
* Bước 5: Kết thúc chương trình khi `a > n`

---

# Bài tập 8: In dãy số 1, -3, 7, -15, 31, ... n

> **Đề bài:**
> In dãy số 1, -3, 7, -15, 31, ... (n là số nhập vào từ bàn phím)

### Hướng dẫn các bước thực hiện

* Bước 1: Sử dụng `do-while` để yêu cầu nhập vào một số nguyên dương n từ bàn phím
* Bước 2: Đặt biến `a` với giá trị khởi tạo là 1
* Bước 3: Đặt biến dấu với giá trị khởi tạo là 1 (sẽ thay đổi dấu sau mỗi bước)
* Bước 4: Sử dụng vòng lặp `while` kiểm tra điều kiện `a <= n`
* Bước 5: Trong mỗi lần lặp, in ra giá trị của `a` (với dấu tương ứng), sau đó cập nhật `a` theo quy luật của dãy số (`a = a * 2 + 1`)
* Bước 6: Đảo ngược dấu
* Bước 7: Kết thúc chương trình khi `a > n`

---

# Bài tập 9: Tính tổng S = 1 + 1/2 + 1/3 + ... + 1/n

> **Đề bài:**
> Viết chương trình tính `S = 1 + 1/2 + 1/3 + ... + 1/n`, với n được nhập từ bàn phím

### Hướng dẫn các bước thực hiện

* Bước 1: Sử dụng `do-while` để yêu cầu nhập vào một số nguyên dương n từ bàn phím
* Bước 2: Khởi tạo biến `sum` (đại diện cho S) với giá trị ban đầu là `0.0` (để tính toán với số thực)
* Bước 3: Sử dụng vòng lặp `for` từ `i = 1` đến `i <= n`, tăng `i` sau mỗi lần lặp
* Bước 4: Trong mỗi lần lặp, cập nhật `sum = sum + 1.0 / i`
  * Lưu ý rằng `1.0 / i` được sử dụng để tính toán số thực chính xác, nếu không số thập phân sẽ bị cắt đi và kết quả sẽ sai
* Bước 5: Sau khi vòng lặp kết thúc, in giá trị của `sum` ra màn hình

---

# Bài tập 10: Tính tổng S = 1 + 1/3! + 1/5! + ... + 1/(2n−1)!

> **Đề bài:**
> Viết chương trình tính `S = 1 + 1/3! + 1/5! + ... + 1/(2n−1)!`, với n được nhập từ bàn phím

### Hướng dẫn các bước thực hiện

#### Cách 1: Sử dụng 2 vòng lặp lồng nhau

* Bước 1: Sử dụng `do-while` để yêu cầu nhập vào một số nguyên dương n từ bàn phím
* Bước 2: Khởi tạo biến `sum` với giá trị ban đầu là `0.0` (để tính toán với số thực)
* Bước 3: Sử dụng vòng lặp `for` từ `i = 1` đến `i <= n`, tăng `i` sau mỗi lần lặp
* Bước 4: Trong mỗi lần lặp, tính giai thừa của số (`2i − 1`) bằng cách sử dụng một vòng lặp `for` khác từ `j = 1` đến `j <= (2i − 1)` 
  * Khởi tạo biến `fact = 1`, sau đó `fact = fact * j`
* Bước 5: Cập nhật `sum = sum + 1.0/fact`
  * Lưu ý rằng `1.0/fact` cần được tính như một phép toán số thực
* Bước 6: Sau khi vòng lặp kết thúc, in giá trị của `sum` ra màn hình

#### Cách 2: Sử dụng 1 vòng lặp

* Bước 1: Sử dụng `do-while` để yêu cầu nhập vào một số nguyên dương n từ bàn phím
* Bước 2: Khởi tạo biến `sum` với giá trị ban đầu là `0.0` (để tính toán với số thực) và biến `fact` với giá trị ban đầu là 1
* Bước 3: Sử dụng vòng lặp `for` từ `i = 1` đến `i <= n`, tăng `i` sau mỗi lần lặp
* Bước 4: Trong mỗi lần lặp, cập nhật `sum = sum + 1/fact`, và cập nhật biến `fact` bằng cách nhân `fact` với `(2 * i) * (2 * i + 1)`
* Bước 5: Sau khi vòng lặp kết thúc, in giá trị của `sum` ra màn hình

---
