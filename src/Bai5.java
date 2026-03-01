import java.util.TreeSet;

class Patient implements Comparable<Patient> {
    private String name;
    private int severity;
    private int arrivalTime;

    public Patient(String name, int severity, int arrivalTime) {
        this.name = name;
        this.severity = severity;
        this.arrivalTime = arrivalTime;
    }

    public String getName() {
        return name;
    }

    public int getSeverity() {
        return severity;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    // Quy tắc sắp xếp
    @Override
    public int compareTo(Patient other) {
        // Ưu tiên theo severity trước
        if (this.severity != other.severity) {
            return this.severity - other.severity;
        }
        // Nếu cùng severity → so arrivalTime
        return this.arrivalTime - other.arrivalTime;
    }

    @Override
    public String toString() {
        String mucDo = switch (severity) {
            case 1 -> "Nguy kịch";
            case 2 -> "Nặng";
            case 3 -> "Nhẹ";
            default -> "Không xác định";
        };
        return name + " (Mức " + severity + " - " + mucDo + ", đến lúc " + arrivalTime + ")";
    }
}

public class Bai5 {
    public static void main(String[] args) {

        TreeSet<Patient> hangDoi = new TreeSet<>();

        hangDoi.add(new Patient("Bệnh nhân A", 3, 800));
        hangDoi.add(new Patient("Bệnh nhân B", 1, 815));
        hangDoi.add(new Patient("Bệnh nhân C", 1, 805));

        System.out.println("Thứ tự xử lý cấp cứu:");
        for (Patient p : hangDoi) {
            System.out.println(p);
        }
    }
}