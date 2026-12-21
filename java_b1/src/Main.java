import java.util.Scanner;

// tên class phải trùng vs tên file
public class Main {
    // tên main ko đc sửa vì đây là nơi java chạy code
    public static void main(String[] args) {

        // đây là comment code
        // java sẽ ko đi qua những comment code này
        // ctrl + / - windows
        // làm quen in dữ liệu ra màn hình terminal
        System.out.println("Hello world");
        System.out.println("tôi tên my");
        System.out.println("tôi hc khóa fullstack testing");

        // 1. kb biến
        // 2. số (số nguyên, thực, chuỗi, ký tự)
        // <kdl> <tên biến>;
        // <kdl> <tên biến> = <giá trị mặc định>;
        int soTestCase = 10;
        String ten = "Nguyễn Văn A";
        double thoiGian = 10.5;
        boolean isTrue = true;
        System.out.println(soTestCase);
        System.out.println(ten);
        System.out.println(thoiGian);
        System.out.println(isTrue);

        // ép kiểu
        // số thực -> số nguyên
        int a = (int) 10.5;
        System.out.println(a);

        // chuỗi => số
        int timeout = Integer.parseInt("10");
        // số => chuỗi
        String num = String.valueOf("10");
        System.out.println(timeout);
        System.out.println(num);

        // hằng số - biến lưu trữ giá trị ko đổi
        // BASE_URL, TIMEOUT, USERNAME, TOKEN, ...
        final String BASE_URL = "https://demo5.cybersoft.edu.vn";
        System.out.println(BASE_URL);

        // in chuột - 150000 - true
        String tenSanPham = "chuot";
        int giaTien = 150000;
        boolean isThanhToan = true;
        System.out.println(tenSanPham + " - " + giaTien + " - " + isThanhToan);


        // nhập dữ liệu từ bàn phím
// => Scanner
// B1: tạo đối tượng Scanner
        Scanner scanner = new Scanner(System.in);
// nhập dữ liệu từ bàn phím => label, thông báo cho user biết là nhập cái gì
//        System.out.println("Moi ban nhap so: ");
//        int number1 = Integer.parseInt(scanner.nextLine());
//        System.out.println(number1);

//        System.out.println("Moi ban nhap ho ten: ");
//        String name = scanner.nextLine();
//        System.out.println(name);
//        LƯU Ý: nếu vừa nhập số vừa nhập chữ
        // - dung nextLine() de nhap chu
// - noi nao dung kieu du lieu => convert ve kieu tuong ung
// VD: Integer.parseInt(scanner.nextLine());
// Double.parseDouble(scanner.nextLine());
// Boolean.parseBoolean(scanner.nextLine());
//        System.out.println("Moi ban nhap so thuc: ");
//        double number2 = Double.parseDouble(scanner.nextLine());
//        System.out.println(number2);
// toán tử: + - * /(chia lay nguyen) %(chia lay du)
        int num3 = 10;
        int num4 = 11;
        int sum = num3 + num4;
        System.out.println("Tong 2 số num3 và num4 là " + sum);

// cách 2: không tạo biến sum, gán trực tiếp trong println
        System.out.println("Tong 2 so num3 va num4 la " + (num3 + num4));
        num3 += 1; // num3 = num3 + 1
        num3 += 10; // num3 = num3 + 10
        num3++; // num3 = num3 + 1
        ++num3; // num3 = num3 + 1

        int num5 = 10;
        int num6 = num5++;
        System.out.println(num5);
        System.out.println(num6);
// lên 1 đơn vị (11)
        System.out.println(num5); // 11
        System.out.println(num6); // 10


        int num7 = ++num5; // tăng num5 lên 1 đơn vị sau đó mới gán cho num7
// phép trừ tương tự
// LƯU Ý: phép nhân và phép chia không có (**, //, %% => sai)
// num7 *= 2, num7 /= 2, num7 %= 2

// phép toán logic
        int expected = 200;
        int actual = 404;
        boolean result1 = expected == actual; // false
        boolean result2 = expected != actual; // true
// LƯU Ý: CÁC PHÉP TOÁN SO SÁNH LUÔN ĐI KÈM VỚI CONDITION STATEMENT
// VÀ TOÁN TỬ BA NGÔI (BẢN RÚT GỌN CỦA IF-ELSE)
// nối nhiều điều kiện (&&, ||)
//     false || false = false, true || false = true, false || true = true
// !(phủ định) => làm gọn code
        // if (expected == false) => if (!expected)

// if-else statement
// bài 1: kiểm tra tính chẵn lẻ của số nguyên

        // if-else statement
// bài 1: kiểm tra tính chẵn lẻ của số nguyên
        int soNguyen = 10;
        kiemTraChanLe(soNguyen);

// số chẵn là số chia hết cho 2 => (soNguyen % 2 == 0)
// số lẻ => (soNguyen % 2 != 0) hoặc (soNguyen % 2 == 1)

// bai 2: xep loai hoc luc cua hoc sinh dua vao diem trung binh
// 9 <= diemTB <= 10 => XUAT SAC
// 8 <= diemTB < 9 => GIOI
// 6.5 <= diemTB < 8 => KHA
// 5 <= diemTB < 6.5 => TRUNG BINH
// diemTB < 5 => yeu

        // CACH 1: IF - ELSE IF -... - ELSE
        double diemTB = 7.5;
// TH1: 9 -> 10
// LƯU Ý: JAVA KO HỖ TRỢ VIẾT 9 <= diemTB <= 10
// => tách thành 2 điều kiện. do cần thỏa cả 2 điều kiện
// => dùng && để nối 2 điều kiện

        if(9 <= diemTB && diemTB <= 10) {
            System.out.println("XUAT SAC");
        } else if (8 <= diemTB && diemTB < 9) {
            System.out.println("GIOI");
        } else if (6.5 <= diemTB && diemTB < 8) {
            System.out.println("KHA");
        } else if (5 <= diemTB && diemTB < 6.5) {
            System.out.println("TRUNG BINH");
        } else { // dung cho dien kien sau cung
            System.out.println("YEU");
        }

        // bai 3: tim so lớn nhất trong 3 số nguyên
        int so1 = 5;
        int so2 = 2;
        int so3 = 10;
// maximum = 10
// gán 1 số bất kỳ làm số "lớn nhất"
// lấy số này và so sánh các số còn lại
// nếu số đang xét > số "lớn nhất" => gán số đang xét là số "lon nhat"
// ngược lại => bỏ qua và xét tiếp các số còn lại
// cách này sẽ dùng cho việc duyệt mảng số.....

        int maximum = so1;
        if (so2 > maximum) {
            maximum = so2;
        }

        if (so3 > maximum) {
            maximum = so3;
        }
        System.out.println("So lon nhat la " + maximum);

        // VIET HAM
// HIEN TAI: trong ham main co qua nhieu dong code, muon chay dong code
// nao thi phai comment code o cho khac,...
// => qua cong kenh, phuc tap, kho doc
// giai quyet: tach nho cac dong code thanh tung ham rieng le
// muon dung thi goi ham
//   cu phap
// <pham vi truy cap: public, private, protected>

// bai 1: viet ham kiem tra tinh chan le cua mot so nguyen
// nguyen tac mo hinh 3 khoi
// input - output - process
// input: so nguyen -> int soNguyen -> tham so cua ham
// output: tuy yeu cau
//   - in true/false => boolean -> kieu du lieu cua ham
//   - in thong bao => void
// process:
//   soNguyen % 2 == 0 => so chan
//   nguoc lai => so le
        public static void kiemTraChanLe(int soNguyen) {
            if (soNguyen % 2 == 0) {
                System.out.println("So " + soNguyen + " la so chan");
            } else {
                System.out.println("So " + soNguyen + " la so le");
            }
        }




    }
}