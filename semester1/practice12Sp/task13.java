package practice12Sp;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class task13 {
    public static void main(String[] args) {
        Set<StudentRecord> students = new HashSet<>();
        students.add(new StudentRecord("ST001", "Іван Петренко", 85.5));
        students.add(new StudentRecord("ST002", "Олена Коваль", 92.0));
        students.add(new StudentRecord("ST003", "Андрій Шевченко", 78.5));
        students.add(new StudentRecord("ST004", "Марія Бондар", 95.0));
        students.add(new StudentRecord("ST001", "Іван Петренко", 98.0));
        System.out.println("Кількість студентів: " + students.size());
        System.out.println("\nСписок студентів:");
        for (StudentRecord student : students) {
            System.out.println(student);
        }
        System.out.println("\nПеревірка дубліката:");
        System.out.println(students.contains(
                new StudentRecord("ST001", "Інше ім'я", 50.0)
        ));
    }
}
class StudentRecord {
    private final String studentId;
    private String fullName;
    private double gpa;
    public StudentRecord(String studentId, String fullName, double gpa) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.gpa = gpa;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof StudentRecord)) return false;
        StudentRecord student = (StudentRecord) obj;
        return Objects.equals(studentId, student.studentId);
    }
    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }
    @Override
    public String toString() {
        return "StudentRecord{" +
                "studentId='" + studentId + '\'' +
                ", fullName='" + fullName + '\'' +
                ", gpa=" + gpa +
                '}';
    }
}

