# Bài tập 1: Mảng một chiều và các thao tác trên mảng

> **Đề bài:**
> Hãy viết một chương trình Java thực hiện các chức năng sau liên quan đến mảng một chiều: <br>
> 1. Các thao tác nhập xuất
>    * a. Nhập mảng
>    * b. Xuất mảng
> 2. Các thao tác kiểm tra
>    * a. Mảng có phải là mảng toàn chẵn?
>    * b. Mảng có phải là mảng toàn số nguyên tố?
>    * c. Mảng có phải là mảng tăng dần?
> 3. Các thao tác tính toán
>    * a. Đếm số lượng phần tử lẻ có trong mảng a
>    * b. Tính tổng số dương lẻ của mảng a
>    * c. Có bao nhiêu số chia hết cho 4 nhưng không chia hết cho 5
>    * d. Tổng các số nguyên tố có trong mảng
> 4. Các thao tác tìm kiếm
>    * a. Vị trí cuối cùng của phần tử x trong mảng
>    * b. Vị trí số nguyên tố đầu tiên trong mảng nếu có
>    * c. Tìm số dương nhỏ nhất trong mảng
>    * d. Nhập vào phần tử k, tìm xem k có xuất hiện trong mảng a không. Nếu có chỉ ra các vị trí của k trong mảng
>    * e. Tìm giá trị lớn nhất và nhỏ nhất của mảng a

### Hướng dẫn các bước thực hiện

1. Các thao tác nhập xuất
   * a. Nhập mảng: Tạo phương thức `inputArray()`
     * Nhận một mảng làm tham số đầu vào
     * Sử dụng một vòng lặp `for` để yêu cầu người dùng nhập giá trị cho từng phần tử của mảng
   * b. Xuất mảng: Tạo phương thức `outputArray()`
     * Nhận một mảng làm tham số đầu vào
     * Sử dụng một vòng lặp `for` để in ra từng phần tử của mảng

2. Các thao tác kiểm tra
   * a. Mảng có phải là mảng toàn chẵn: Tạo phương thức `isAllEven()`
     * Nhận một mảng làm tham số đầu vào
     * Duyệt qua mảng và kiểm tra từng phần tử
     * Nếu phát hiện một phần tử lẻ, trả về `false`
     * Nếu không có phần tử lẻ nào, trả về `true`
   * b. Mảng có phải là mảng toàn số nguyên tố: Tạo phương thức `isAllPrime()`
     * Nhận một mảng làm tham số đầu vào
     * Duyệt qua mảng và kiểm tra từng phần tử
     * Nếu phát hiện một phần tử không phải số nguyên tố, trả về `false`
     * Nếu tất cả các phần tử đều là số nguyên tố, trả về `true`
   * c. Mảng có phải là mảng tăng dần: Tạo phương thức `isAscending()`
     * Nhận một mảng làm tham số đầu vào
     * Duyệt qua mảng và so sánh từng cặp phần tử liền tiếp
     * Nếu phát hiện một cặp phần tử mà phần tử sau nhỏ hơn hoặc bằng phần tử trước, trả về `false`
     * Nếu không có cặp phần tử nào vi phạm điều kiện trên, trả về `true`

3. Các thao tác tính toán
   * a. Đếm số lượng phần tử lẻ có trong mảng a: Tạo phương thức `countOddElements()`
     * Khởi tạo một biến đếm `count` với giá trị ban đầu là 0
     * Duyệt qua mảng
     * Đối với mỗi phần tử, nếu phần tử đó lẻ (ví dụ: `value % 2 != 0`), tăng biến `count` lên 1
     * Trả về giá trị của `count`
   * b. Tính tổng số dương lẻ của mảng a: Tạo phương thức `sumPositiveOdd()`
     * Khởi tạo biến `sum` với giá trị ban đầu là 0
     * Duyệt qua mảng
     * Đối với mỗi phần tử, nếu phần tử đó là số dương lẻ, thêm nó vào `sum`
     * Trả về giá trị của `sum`
   * c. Có bao nhiêu số chia hết cho 4 nhưng không chia hết cho 5: Tạo phương thức `countDivisibleBy4NotBy5()`
     * Khởi tạo biến count với giá trị ban đầu là 0
     * Duyệt qua mảng
     * Đối với mỗi phần tử, nếu phần tử đó chia hết cho 4 và không chia hết cho 5, tăng biến `count` lên 1
     * Trả về giá trị của `count`
   * d. Tổng các số nguyên tố có trong mảng: Tạo phương thức `sumPrimes()`
     * Khởi tạo biến `sum` với giá trị ban đầu là 0
     * Duyệt qua mảng
     * Đối với mỗi phần tử, kiểm tra nếu nó là số nguyên tố (có thể sử dụng phương thức `isPrime()` từ phần trước) thì thêm giá trị của nó vào `sum`
     * Trả về giá trị của `sum`

4. Các thao tác tìm kiếm
   * a. Vị trí cuối cùng của phần tử x trong mảng: Tạo phương thức `lastIndexOf()`
     * Bắt đầu duyệt mảng từ phần tử cuối cùng
     * Nếu phát hiện phần tử có giá trị bằng `x`, trả về vị trí hiện tại
     * Nếu không tìm thấy, trả về -1
   * b. Vị trí số nguyên tố đầu tiên trong mảng nếu có: Tạo phương thức `firstPrimeIndex()`
     * Duyệt mảng từ phần tử đầu tiên
     * Sử dụng phương thức `isPrime()` để kiểm tra xem một số có phải là số nguyên tố không
     * Nếu phát hiện số nguyên tố, trả về vị trí hiện tại
     * Nếu không tìm thấy, trả về -1
   * c. Tìm số dương nhỏ nhất trong mảng: Tạo phương thức `findMinPositive()`
     * Đặt giá trị ban đầu là giới hạn trên của kiểu `int`
     * Duyệt mảng và so sánh từng phần tử
     * Cập nhật giá trị nhỏ nhất nếu phần tử hiện tại dương và nhỏ hơn giá trị nhỏ nhất hiện tại
     * Trả về giá trị nhỏ nhất
   * d. Nhập vào phần tử `k`, tìm xem `k` có xuất hiện trong mảng `a` không. Nếu có chỉ ra các vị trí của `k` trong mảng: Tạo phương thức `findElementInArray()`
     * Duyệt mảng từ phần tử đầu tiên
     * Nếu phần tử hiện tại bằng `k`, thêm vị trí của nó vào danh sách kết quả
     * Trả về danh sách kết quả
   * e. Tìm giá trị lớn nhất và nhỏ nhất của mảng `a`: 
     * Tạo phương thức `findMin()`
       * Đặt giá trị ban đầu cho `min` phần tử đầu tiên của mảng
       * Duyệt mảng và cập nhật giá trị `min` dựa trên giá trị hiện tại của mỗi phần tử
       * Trả về giá trị `min` 
     * Tạo phương thức `findMax()`
       * Đặt giá trị ban đầu cho `max` phần tử đầu tiên của mảng
       * Duyệt mảng và cập nhật giá trị `max` dựa trên giá trị hiện tại của mỗi phần tử
       * Trả về giá trị `max`

---

# Bài tập 2: Sử dụng mảng một chiều để quản lý thông tin nhân viên

> **Đề bài:**
> Sử dụng các mảng 1 chiều để xử lý bài nhập thông tin cho n nhân viên gồm: <br>
> * `String[] hoTen`
> * `int[] tuoi`
> * `String[] gioiTinh`
> * `double[] luongCoBan`
> * `double[] diemTB` 

**Gợi ý**: Mỗi thông tin (ví dụ họ tên) sẽ được lưu ở 1 mảng riêng, thông tin của 1 nhân viên được xác định bằng vị trí của nhân viên đó trong các mảng
* Ví dụ: `hoTen[1]`, `gioiTinh[1]`... sẽ chứa thông tin của nhân viên thứ 2 (vì mảng bắt đầu bằng chỉ số 0)
* Tương tự, `hoTen[n]`, `gioiTinh[k]`... sẽ chứa thông tin của nhân viên thứ k+1

### Hướng dẫn các bước thực hiện

* Bước 1: Khởi tạo mảng
  * Khởi tạo 5 mảng để lưu trữ thông tin về họ tên, tuổi, giới tính, mức lương cơ bản, điểm trung bình tốt nghiệp đại học (theo thang điểm 10)
  * Ví dụ:
    ```java
      String[] hoTen = new String[5];
      int[] tuoi = new int[5];
    ```

* Bước 2: Tạo phương thức nhập và xuất thông tin nhân viên tại vị trí index
* Bước 3: Xử lý trong phương thức main:
  * Sử dụng vòng lặp để xử lý việc nhập và xuất thông tin
