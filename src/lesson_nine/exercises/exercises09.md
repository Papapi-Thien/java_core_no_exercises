# Bài tập 1: Các thao tác xử lý mảng 1 chiều

> **Đề bài:**
> Viết chương trình thực hiện công việc sau:
>* a. Nhập/Xuất ma trận vuông A (n dòng, n cột) gồm các phần tử kiểu int
>* b. Tính tích các số là bội số của 3 nằm trên dòng đầu tiên của ma trận
>* c. Tạo ra mảng một chiều X với X[i] là các giá trị lớn nhất trên từng dòng i của ma trận A. In X ra
>* d. Tính tổng các số là bội số của 5 nằm trên hàng cuối cùng của ma trận
>* e. Tìm số lớn nhất trên đường chéo chính của ma trận
>* f. Tìm số nhỏ nhất trên đường chéo phụ của ma trận
>* g. Đếm số lượng số nguyên tố trong ma trận
>* h. Hoán đổi 2 dòng của ma trận
>* i. Hoán đổi 2 cột của ma trận

**Hint**:
* Đường chéo chính: là các phần tử có chỉ số dòng bằng chỉ số cột
* Đường chéo phụ: là các phần tử có tổng chỉ số dòng và chỉ số cột là `n-1` (đối với ma trận vuông)

### Hướng dẫn các bước thực hiện

* a. Nhập/Xuất ma trận A (n dòng, n cột) gồm các phần tử kiểu `int`
  * Yêu cầu người dùng nhập vào kích thước n của ma trận
  * Sử dụng hai vòng lặp lồng nhau để nhập từng phần tử của ma trận từ người dùng
  * Sử dụng hai vòng lặp lồng nhau để xuất ma trận đã nhập
* b. Tính tích các số là bội số của 3 nằm trên dòng đầu tiên của ma trận
  * Khởi tạo biến tích với giá trị 1
  * Duyệt qua mỗi phần tử trên dòng đầu tiên
  * Kiểm tra nếu phần tử đó chia hết cho 3 thì nhân nó vào biến tích
  * Trả về biến tích
* c. Tạo ra mảng một chiều X với X[i] là các giá trị lớn nhất trên từng dòng i của ma trận A
  * Khởi tạo mảng một chiều X có kích thước n
  * Sử dụng vòng lặp để duyệt qua từng dòng của ma trận
  * Tại mỗi dòng, tìm giá trị lớn nhất và gán cho X[i]
  * Trả về mảng X
* d. Tính tổng các số là bội số của 5 nằm trên hàng cuối cùng của ma trận
  * Khởi tạo biến tổng với giá trị 0
  * Duyệt qua mỗi phần tử trên hàng cuối cùng
  * Kiểm tra nếu phần tử đó chia hết cho 5 thì cộng nó vào biến tổng
  * Trả về giá trị của biến tổng
* e. Tìm số lớn nhất trên đường chéo chính của ma trận
  * Khởi tạo biến max với giá trị là phần tử đầu tiên của đường chéo chính
  * Duyệt qua các phần tử trên đường chéo chính và so sánh với biến max
  * Cập nhật biến max nếu tìm thấy giá trị lớn hơn
  * Trả về giá trị của biến max
* f. Tìm số nhỏ nhất trên đường chéo phụ của ma trận
  * Khởi tạo biến min với giá trị là phần tử đầu tiên của đường chéo phụ
  * Duyệt qua các phần tử trên đường chéo phụ và so sánh với biến min
  * Cập nhật biến min nếu tìm thấy giá trị nhỏ hơn
  * Trả về giá trị biến min
* g. Đếm số lượng số nguyên tố trong ma trận
  * Khởi tạo biến đếm với giá trị 0
  * Sử dụng hai vòng lặp để duyệt qua từng phần tử của ma trận
  * Kiểm tra nếu phần tử đó là số nguyên tố thì tăng biến đếm
  * Trả về giá trị của biến đếm
* h. Hoán đổi 2 dòng của ma trận
  * Yêu cầu người dùng nhập vào 2 dòng muốn hoán đổi: d1 và d2
  * Dùng một mảng tạm để hoán đổi dữ liệu giữa 2 dòng
  * Xuất ma trận sau khi đã hoán đổi
* i. Hoán đổi 2 cột của ma trận
  * Yêu cầu người dùng nhập vào 2 cột muốn hoán đổi: c1 và c2
  * Dùng một mảng tạm để hoán đổi dữ liệu giữa 2 cột
  * Xuất ma trận sau khi đã hoán đổi

---

# Bài tập 2: Quản lý thông tin nhân viên sử dụng ArrayList

> **Đề bài:**
> Trước đây, chúng ta đã sử dụng mảng một chiều để quản lý thông tin của nhân viên.<br>
> Trong bài tập này, chúng ta sẽ chuyển sang sử dụng ArrayList – một cấu trúc dữ liệu linh hoạt hơn mảng một chiều.

### Hướng dẫn các bước thực hiện

* Bước 1: Khởi tạo `ArrayList`
  * Khởi tạo các ArrayList để lưu trữ thông tin về họ tên, tuổi, giới tính, mức lương cơ bản, điểm trung bình tốt nghiệp đại học (theo thang điểm 10)
    ```java
      ArrayList<String> hoTen = new ArrayList<>();
      ArrayList<Integer> tuoi = new ArrayList<>();
      // và cứ tiếp tục như thế...
    ```
* Bước 2: Tạo phương thức nhập và xuất thông tin nhân viên tại vị trí `index`
  * Một số khác biệt giữa `ArrayList` và `Array`
    * Truy xuất dữ liệu:
      * Sử dụng mảng: `hoTen[0]`
      * Sử dụng ArrayList: `hoTen.get(0)`
    * Cập nhật thông tin:
      * Sử dụng mảng: `hoTen[0] = "Nguyễn Văn A";`
      * Sử dụng ArrayList: `hoTen.set(0, "Nguyễn Văn A");`
* Bước 3: Xử lý trong phương thức `main()`
  * Sử dụng vòng lặp để xử lý việc nhập và xuất thông tin

---

# Bài tập 3: Các thao tác trên ArrayList để quản lý thông tin nhân viên

> **Đề bài:**
> Dựa vào ArrayList đã được tạo từ bài trước, hãy tiến hành thực hiện các yêu cầu sau:
> * a. Tìm nhân viên có điểm trung bình cao nhất
> * b. Tìm nhân viên theo họ tên
> * c. Sắp xếp nhân viên theo độ tuổi tăng dần (sử dụng thuật toán đổi chỗ trực tiếp Interchange Sort để hoán đổi đồng thời cả 5 ArrayList dựa trên tuổi)

* Lưu ý:
  * Phải cẩn thận khi thực hiện hoán vị cả 5 ArrayList, đảm bảo rằng mỗi thông tin của nhân viên được giữ nguyên và không bị thay đổi vị trí với những thông tin khác của nhân viên đó