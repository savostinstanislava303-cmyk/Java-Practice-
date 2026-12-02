package practice12Sp;
 import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
public class task21 {
    public static void main(String[] args) {
        List<String> commands = new ArrayList<>(
                List.of("START", "LOAD", "ERROR_TEMP", "PROCESS", "STOP")
        );
        ListIterator<String> lit = commands.listIterator();
        while (lit.hasNext()) {
            String command = lit.next();
            if (command.equals("ERROR_TEMP")) {
                lit.set("RETRY");
            }
            if (command.equals("LOAD")) {
                lit.add("VALIDATE");
            }
        }
        System.out.println("Updated commands: " + commands);
    }
}
