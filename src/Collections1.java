import java.util.*;
import java.util.stream.Collectors;

public class Collections1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Write names: ");
        String name = sc.nextLine();

        List<String> sortedNames = Arrays.stream(name.split(",")).map(String::trim).sorted().collect(Collectors.toList());
        System.out.println("Ordered names: " + sortedNames + "");
    }
}
