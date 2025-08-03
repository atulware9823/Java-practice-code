
import java.util.Scanner;

public class RevString {
    public static void main(String[] args) {
        String org;
        try (Scanner scanner = new Scanner(System.in)) {
            org = scanner.nextLine();
            // scanner.nextLine();
        }
        String rev = new StringBuilder(org).reverse().toString();
        System.out.println(rev);

        
    }
}
