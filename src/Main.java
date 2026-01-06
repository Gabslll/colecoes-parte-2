import java.util.*;

public class Main {
    public static void main(String[] args) {
        gettingDataPerson();
    }

    private static void gettingDataPerson() {
        Scanner sc = new Scanner(System.in);
        List<String> listaM = new ArrayList<>();
        List<String> listaF = new ArrayList<>();
        String continuar = "S";

        while (continuar.equalsIgnoreCase("S")) {

            System.out.println("Type your name: ");
            String name = sc.nextLine();

            System.out.println("Type your sex (M/F): ");
            String sex = sc.nextLine();

            if (sex.equalsIgnoreCase("M")) {
                listaM.add(name);
                System.out.print("Person added to group male");
            } else if (sex.equalsIgnoreCase("F")) {
                listaF.add(name);
                System.out.print("Person added to group female");
            } else {
                System.out.println("Invalid sex option.");
            }

            System.out.print("\nDo you want add more persons? S/N");
            continuar = sc.nextLine();
        }

        System.out.println("List of persons the group M: " + listaM);
        System.out.println("\nList of persons the group F: " + listaF);

        sc.close();
    }
}