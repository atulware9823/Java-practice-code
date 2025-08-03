import java.util.Scanner;

public class HCF{
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter two no:");
            int a = sc.nextInt();
            int b = sc.nextInt();
            int res = calHCF(a,b);

            System.out.println(res);
        }
    }

    public static int calHCF(int a, int b) {
        int min = (a<b)?a:b;
            int hcf = 0;
            for(int i=1; i<=min; i++){
                if(a%i==0 && b%i==0){
                    hcf=i;
                }
            }
        return hcf;
    }
}