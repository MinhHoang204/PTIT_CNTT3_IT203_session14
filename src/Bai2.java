import java.util.HashMap;
import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        // Tạo HashMap lưu danh mục thuốc
        HashMap<String, String> danhMucThuoc = new HashMap<>();

        // Thêm 5 loại thuốc
        danhMucThuoc.put("T01", "Paracetamol");
        danhMucThuoc.put("T02", "Ibuprofen");
        danhMucThuoc.put("T03", "Aspirin");
        danhMucThuoc.put("T04", "Amoxicillin");
        danhMucThuoc.put("T05", "Vitamin C");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập mã thuốc: ");
        String maThuoc = scanner.nextLine();

        // Kiểm tra mã thuốc
        if (danhMucThuoc.containsKey(maThuoc)) {
            System.out.println("Tên thuốc: " + danhMucThuoc.get(maThuoc));
        } else {
            System.out.println("Thuốc không tồn tại.");
        }

        scanner.close();
    }
}
