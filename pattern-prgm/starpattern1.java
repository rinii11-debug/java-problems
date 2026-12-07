
import java.util.Scanner;

public class starpattern1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int inp = sc.nextInt();

        for (int line = 1; line <= inp; line++) {
            for (int start = 1; start <= line; start++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
