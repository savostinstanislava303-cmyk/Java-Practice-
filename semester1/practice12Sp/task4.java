package practice12Sp;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class task4 {
    public static String findFirstDuplicate(List<String> ids) {
        Set<String> seen = new HashSet<>();
        for (String id : ids) {

            if (!seen.add(id)) {
                return id;
            }
        }
        return null;
    }
    public static void main(String[] args) {
        List<String> receiptIds = List.of(
                "TRX-101",
                "TRX-205",
                "TRX-310",
                "TRX-101",
                "TRX-450",
                "TRX-205"
        );
        List<String> uniqueIds = List.of(
                "TRX-101",
                "TRX-205",
                "TRX-310",
                "TRX-450"
        );
        System.out.println("Список з дублікатами: "
                + findFirstDuplicate(receiptIds));
        System.out.println("Унікальний список: "
                + findFirstDuplicate(uniqueIds));
    }
}

