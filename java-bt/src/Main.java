import java.util.Arrays;
import java.util.Scanner;

public class Main {

    // ==================== CẤP ĐỘ 1 ====================

    // Bài 1: Xóa nguyên âm (a, e, i, o, u) trong chuỗi, không dùng hàm xóa có sẵn
    public static String xoaNguyenAm(String str) {
        if (str == null) return null;
        StringBuilder ketQua = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            char lower = Character.toLowerCase(c);
            if (lower != 'a' && lower != 'e' && lower != 'i' && lower != 'o' && lower != 'u') {
                ketQua.append(c);
            }
        }
        return ketQua.toString();
    }

    // Bài 2: Tìm giá trị lớn thứ hai trong mảng số nguyên
    public static int timMaxThuHai(int[] arr) {
        if (arr == null || arr.length < 2) {
            return Integer.MIN_VALUE;
        }
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        for (int x : arr) {
            if (x > max1) {
                max2 = max1;
                max1 = x;
            } else if (x > max2 && x != max1) {
                max2 = x;
            }
        }
        return max2;
    }

    // Bài 3: Tính tổng các số chẵn từ 0 đến n
    public static int tinhTongChan(int n) {
        if (n < 0) return 0;
        int tong = 0;
        for (int i = 0; i <= n; i += 2) {
            tong += i;
        }
        return tong;
    }

    // Bài 4: Đếm số từ trong chuỗi
    public static int demSoTu(String str) {
        if (str == null || str.trim().isEmpty()) {
            return 0;
        }
        return str.trim().split("\\s+").length;
    }

    // Bài 5: In chữ cái đầu của mỗi từ
    public static String layChuCaiDau(String str) {
        if (str == null || str.trim().isEmpty()) {
            return "";
        }
        String[] words = str.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            sb.append(Character.toUpperCase(words[i].charAt(0)));
            if (i < words.length - 1) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    // ==================== CẤP ĐỘ 2 ====================

    // Bài 1: Tính thuế thu nhập cá nhân theo từng bậc (đơn vị: triệu đồng)
    public static double tinhThue(double thuNhap) {
        if (thuNhap <= 0) return 0;
        double thue = 0;
        double[][] bacThue = {
                {0, 5, 0.05},
                {5, 10, 0.10},
                {10, 18, 0.15},
                {18, 32, 0.20},
                {32, 52, 0.25},
                {52, 80, 0.30}
        };
        for (double[] bac : bacThue) {
            if (thuNhap > bac[0]) {
                double phanChiuThue = Math.min(thuNhap, bac[1]) - bac[0];
                thue += phanChiuThue * bac[2];
            } else {
                break;
            }
        }
        if (thuNhap > 80) {
            thue += (thuNhap - 80) * 0.35;
        }
        return thue;
    }

    // Bài 2: Kiểm tra chuỗi đối xứng (palindrome)
    public static boolean isPalindrome(String str) {
        if (str == null) return false;
        int left = 0;
        int right = str.length() - 1;
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // Bài 3: Xóa ký tự lặp lại trong chuỗi (giữ ký tự xuất hiện đầu tiên)
    public static String xoaKyTuLap(String str) {
        if (str == null) return null;
        boolean[] seen = new boolean[65536];
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (!seen[c]) {
                seen[c] = true;
                sb.append(c);
            }
        }
        return sb.toString();
    }

    // ==================== CẤP ĐỘ 3 ====================

    // Bài 1: Two Sum II (mảng tăng dần, trả về index bắt đầu từ 1)
    public static int[] twoSum(int[] numbers, int target) {
        if (numbers == null) return new int[]{};
        int left = 0;
        int right = numbers.length - 1;
        while (left < right) {
            int sum = numbers[left] + numbers[right];
            if (sum == target) {
                return new int[]{left + 1, right + 1};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[]{};
    }

    // Bài 2: Longest Palindromic Substring
    private static int expand(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        return right - left - 1;
    }

    public static String longestPalindrome(String s) {
        if (s == null || s.length() < 2) return s;
        int start = 0;
        int maxLen = 1;
        for (int i = 0; i < s.length(); i++) {
            int len1 = expand(s, i, i);
            int len2 = expand(s, i, i + 1);
            int len = Math.max(len1, len2);
            if (len > maxLen) {
                maxLen = len;
                start = i - (len - 1) / 2;
            }
        }
        return s.substring(start, start + maxLen);
    }

    // Bài 3: Minimum Window Substring
    public static String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) return "";
        int[] need = new int[128];
        for (char c : t.toCharArray()) {
            need[c]++;
        }

        int left = 0;
        int right = 0;
        int count = t.length();
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        while (right < s.length()) {
            char rChar = s.charAt(right);
            if (need[rChar] > 0) count--;
            need[rChar]--;
            right++;

            while (count == 0) {
                if (right - left < minLen) {
                    minLen = right - left;
                    start = left;
                }
                char lChar = s.charAt(left);
                need[lChar]++;
                if (need[lChar] > 0) count++;
                left++;
            }
        }
        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }

    // ==================== MAIN ====================

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== MENU BAI TAP JAVA FOR TESTER (CYBERSOFT) ===");
        System.out.println("1. Xoa nguyen am (L1 - Bai 1)");
        System.out.println("2. Max thu 2 trong mang (L1 - Bai 2)");
        System.out.println("3. Tong so chan 0..n (L1 - Bai 3)");
        System.out.println("4. Dem so tu (L1 - Bai 4)");
        System.out.println("5. Chu cai dau moi tu (L1 - Bai 5)");
        System.out.println("6. Tinh thue TNCN (L2 - Bai 1)");
        System.out.println("7. Kiem tra chuoi doi xung (L2 - Bai 2)");
        System.out.println("8. Xoa ky tu lap lai (L2 - Bai 3)");
        System.out.println("9. Two Sum II (L3 - Bai 1)");
        System.out.println("10. Longest Palindromic Substring (L3 - Bai 2)");
        System.out.println("11. Minimum Window Substring (L3 - Bai 3)");
        System.out.print("Chon bai (1-11): ");

        int chon = sc.nextInt();
        sc.nextLine(); // Xóa ký tự xuống dòng còn sót

        switch (chon) {
            case 1:
                System.out.print("Nhap chuoi: ");
                String s1 = sc.nextLine();
                System.out.println("Ket qua: " + xoaNguyenAm(s1));
                break;
            case 2:
                System.out.println("Test [1,3,4,5,0,2]: " + timMaxThuHai(new int[]{1, 3, 4, 5, 0, 2}));
                System.out.println("Test [10,5,10]: " + timMaxThuHai(new int[]{10, 5, 10}));
                System.out.println("Test [3]: " + timMaxThuHai(new int[]{3}));
                break;
            case 3:
                System.out.print("Nhap n: ");
                int n = sc.nextInt();
                System.out.println("Tong chan: " + tinhTongChan(n));
                break;
            case 4:
                System.out.print("Nhap chuoi: ");
                String s4 = sc.nextLine();
                System.out.println("So tu: " + demSoTu(s4));
                break;
            case 5:
                System.out.print("Nhap chuoi: ");
                String s5 = sc.nextLine();
                System.out.println("Chu cai dau: " + layChuCaiDau(s5));
                break;
            case 6:
                System.out.print("Nhap thu nhap hang nam (trieu dong): ");
                double thuNhap = sc.nextDouble();
                System.out.printf("So thue phai tra: %.2f trieu dong%n", tinhThue(thuNhap));
                break;
            case 7:
                System.out.print("Nhap chuoi: ");
                String s7 = sc.nextLine();
                System.out.println("Doi xung: " + isPalindrome(s7));
                break;
            case 8:
                System.out.print("Nhap chuoi: ");
                String s8 = sc.nextLine();
                System.out.println("Ket qua: " + xoaKyTuLap(s8));
                break;
            case 9:
                System.out.println("Test [2,7,11,15], target=9: " + Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));
                break;
            case 10:
                System.out.print("Nhap chuoi: ");
                String s10 = sc.nextLine();
                System.out.println("Longest palindrome: " + longestPalindrome(s10));
                break;
            case 11:
                System.out.print("Nhap chuoi s: ");
                String s = sc.nextLine();
                System.out.print("Nhap chuoi t: ");
                String t = sc.nextLine();
                System.out.println("Min window: " + minWindow(s, t));
                break;
            default:
                System.out.println("Lua chon khong hop le.");
                break;
        }

        sc.close();
    }
}
