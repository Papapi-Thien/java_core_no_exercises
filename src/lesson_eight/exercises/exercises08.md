# Bài tập 1: Các thao tác xử lý mảng 1 chiều

> **Đề bài:**
> Hãy viết một chương trình Java thực hiện các thao tác xử lý sau liên quan đến mảng một chiều:
>* a. Tách các số nguyên tố có trong mảng a đưa vào mảng b
>* b. Tách mảng a thành 2 mảng b (chứa các số nguyên dương) và c (chứa các số còn lại)
>* c. Sắp xếp mảng giảm dần
>* d. Sắp xếp mảng sao cho các số dương đứng đầu mảng giảm dần, kế đến là các số âm tăng dần, cuối cùng là các số 0
>* e. Đảo thứ tự các phần tử của mảng a
>* f. Kiểm tra xem mảng a có phải là mảng đối xứng hay không\
>  * Ví dụ: Mảng sau là mảng đối xứng {1, 2, 4, 7, 3, 7, 4, 2, 1}
>* g. Đếm số cặp số đối xứng trong mảng
>  * Ví dụ: Mảng sau {1, 2, 8, 7, 3, 7, 4, 2, 1} có 3 cặp số đối xứng

### Hướng dẫn các bước thực hiện

* a. Tách các số nguyên tố từ mảng `a` sang mảng `b`
  * Duyệt qua mảng `a` và kiểm tra số nguyên tố
  * Khởi tạo mảng `b` với độ dài bằng số lượng số nguyên tố
  * Duyệt mảng `a`, thêm số nguyên tố vào `b`
  * Trả về mảng `b`
* b. Tách mảng `a` thành 2 mảng `b` và `c`
  * Tương tự với câu a
* c. Sắp xếp mảng giảm dần
    * Sử dụng thuật toán đổi chỗ trực tiếp (Interchange Sort)
* d. Sắp xếp mảng theo yêu cầu
    * Chia `a` thành mảng dương và âm
    * Sắp xếp mảng dương giảm dần, mảng âm tăng dần
    * Kết hợp lại và trả về
* e. Đảo thứ tự các phần tử của mảng `a`
    * Đảo giá trị của các cặp phần tử đầu và cuối trong `a`
* f. Kiểm tra xem mảng a có phải là mảng đối xứng
    * So sánh các cặp phần tử đối xứng trong `a`
    * Trả về kết quả kiểm tra
* g. Đếm số cặp số đối xứng trong mảng
    * Duyệt từ 0 đến `a.length / 2 - 1`, so sánh các cặp đối xứng
    * Tăng biến đếm nếu cặp là đối xứng
    * Trả về số cặp đối xứng

---

# Bài tập 2: Thao Tác với Mảng 1 Chiều trong Java: Thêm, Xóa, Sửa và Số Nguyên Tố

> **Đề bài:**
> Các thao tác thêm/xóa/sửa:
> * a. Sửa các số nguyên tố có trong mảng thành số 0
> * b. Chèn số 0 đằng sau các số nguyên tố trong mảng
> * c. Xóa các phần tử trong mảng `a` có giá trị k được nhập vào từ bàn phím
> * d. Xóa tất cả số nguyên tố có trong mảng
> * e. Chèn 1 phần tử vào vị trí k bất kỳ (lưu ý: cần xóa bớt phần tử cuối cùng)

### Hướng dẫn các bước thực hiện

* Khởi tạo mảng:
  * Nhập số lượng phần tử n của mảng từ bàn phím
  * Nhập mảng a có n phần tử từ bàn phím

* Thực hiện các thao tác:
  * a. Sửa các số nguyên tố trong mảng thành số 0
    * Dùng vòng lặp duyệt qua mảng, nếu là số nguyên tố thì sửa thành số 0

  * b. Chèn số 0 đằng sau các số nguyên tố trong mảng
    * Tạo phương thức `add(int[] array, int index, int value)`:
      * Bước 1: Tạo mảng mới có số lượng phần tử = số phương phần tử + 1
      * Bước 2: Copy giá trị mảng cũ qua mảng mới sao cho phù hợp
      * Bước 3: Chèn value vào vị trí index
      * Bước 4: Trả về mảng mới
    * Sử dụng vòng lặp duyệt qua mảng, nếu là số nguyên tố thì gọi phương thức add ở vị trí index đã viết ở trên

  * c. Xóa các phần tử trong mảng có giá trị k
    * Tạo phương thức `remove(int[] array, int index)`: Remove tại vị trí index
    * Duyệt qua mảng, nếu phần tử trùng với k, gọi phương thức remove đã viết ở trên

  * d. Xóa tất cả số nguyên tố có trong mảng
    * Duyệt qua mảng, nếu số nào là số nguyên tố thì gọi phương thức remove tại vị trí index đó

  * e. Chèn 1 phần tử vào vị trí k bất kỳ
    * Duyệt từ cuối mảng đến vị trí index
    * Đưa phần tử đằng trước xuống phần tử đằng sau
    * Chèn k vào vị trí index

* Hiển thị kết quả:
  * In mảng `a` sau khi thực hiện các thao tác

---

# Bài tập 3: Sắp Xếp Thông Tin Nhân Viên Theo Độ Tuổi Tăng Dần

> **Đề bài:**
> * Sử dụng các mảng 1 chiều để bổ sung xử lý bài nhập thông tin cho n nhân viên ở bài tập 2 của buổi 7 
> * Sắp xếp nhân viên theo độ tuổi tăng dần

### Hướng dẫn các bước thực hiện

* Sử dụng thuật toán Interchange Sort
* So sánh độ tuổi của các nhân viên
* Nếu không thỏa mãn điều kiện (tuổi nhân viên này lớn hơn tuổi nhân viên kia), thực hiện hoán vị cả 5 mảng (Cần hoán vị tất cả các mảng liên quan, không chỉ mảng tuổi)
