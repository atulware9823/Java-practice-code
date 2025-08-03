
import java.util.ArrayList;

public class ValidateInt {
    public static void main(String[] args) {
        ArrayList<String> strings = new ArrayList<>();
        strings.add("Atul");
        strings.add("25");
        strings.add("Nish25");
        strings.add("5");
        strings.add("25.2");

        int valid = 0;
        int invalid = 0;
        for (String arg : strings) {
            try {
                int n = Integer.parseInt(arg);
                valid++;
                System.out.println("Integer: "+n);
            } catch (NumberFormatException e) {
                // int n = Integer.parseInt(arg);
                invalid++;
                System.out.println("Invalid Integer: "+arg);
            }
        }
        System.out.println("Total valid Integer: " +valid);
        System.out.println("Total Invalid Integer: "+ invalid);
    }
}
