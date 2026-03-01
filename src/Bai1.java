import java.util.LinkedHashSet;
import java.util.Arrays;
import java.util.List;

public class Bai1 {
    public static void main(String[] args) {
        List<String> input = Arrays.asList(
                "Nguyễn Văn A – Yên Bái",
                "Trần Thị B – Thái Bình",
                "Nguyễn Văn A – Yên Bái",
                "Lê Văn C – Hưng Yên"
        );

        // Dùng LinkedHashSet để loại trùng và giữ thứ tự
        LinkedHashSet<String> danhSachBenhNhan = new LinkedHashSet<>(input);

        System.out.println("Danh sách gọi khám:");
        for (String ten : danhSachBenhNhan) {
            System.out.println(ten);
        }
    }
}
