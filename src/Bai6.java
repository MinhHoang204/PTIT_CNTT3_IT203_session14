import java.util.*;

class Patients {
    private String name;
    private int age;
    private String department;

    public Patients(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }

    public String getDepartment() {
        return department;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}


public class Bai6 {
    public static void main(String[] args) {
        // Danh sách bệnh nhân đầu vào
        List<Patients> danhSach = Arrays.asList(
                new Patients("Lan", 30, "Tim mạch"),
                new Patients("Hùng", 45, "Nội tiết"),
                new Patients("Mai", 28, "Tim mạch")
        );

        // Map gom nhóm theo khoa
        Map<String, List<Patients>> mapKhoa = new HashMap<>();

        // ===== Gom nhóm =====
        for (Patients p : danhSach) {
            String khoa = p.getDepartment();

            if (!mapKhoa.containsKey(khoa)) {
                mapKhoa.put(khoa, new ArrayList<>());
            }
            mapKhoa.get(khoa).add(p);
        }

        // ===== In cấu trúc Map =====
        System.out.println("Cấu trúc Map:");
        for (Map.Entry<String, List<Patients>> entry : mapKhoa.entrySet()) {
            System.out.println("Key \"" + entry.getKey() + "\" -> Value " + entry.getValue());
        }

        // ===== Hiển thị bệnh nhân của 1 khoa bất kỳ =====
        String khoaCanXem = "Tim mạch";
        System.out.println("\nDanh sách khoa " + khoaCanXem + ": "
                + mapKhoa.get(khoaCanXem));

        // ===== Tìm khoa đông nhất =====
        String khoaDongNhat = "";
        int max = 0;

        for (Map.Entry<String, List<Patients>> entry : mapKhoa.entrySet()) {
            if (entry.getValue().size() > max) {
                max = entry.getValue().size();
                khoaDongNhat = entry.getKey();
            }
        }

        System.out.println("\nKhoa " + khoaDongNhat +
                " đang đông nhất (" + max + " bệnh nhân).");
    }
}
