import java.util.*;

public class Bai4 {
    public static void main(String[] args) {
        List<String> danhSach = Arrays.asList(
                "Cúm A",
                "Sốt xuất huyết",
                "Cúm A",
                "Covid-19",
                "Cúm A",
                "Sốt xuất huyết"
        );

        // TreeMap để tự động sắp xếp theo alphabet
        TreeMap<String, Integer> thongKe = new TreeMap<>();

        // Duyệt danh sách và đếm số ca
        for (String benh : danhSach) {
            if (thongKe.containsKey(benh)) {
                thongKe.put(benh, thongKe.get(benh) + 1);
            } else {
                thongKe.put(benh, 1);
            }
        }

        // In báo cáo
        System.out.println("BÁO CÁO CA BỆNH TRONG NGÀY:");
        for (Map.Entry<String, Integer> entry : thongKe.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " ca");
        }
    }
}
