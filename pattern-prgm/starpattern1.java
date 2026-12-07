public class starpattern1{

    public static void main(String args[]) {
        int inp = 4;
        for (int line = 1; line <= inp; line++) {
            for (int start = 1; start <= line; start++) {
                System.out.print(" * ");
            
            }
               System.out.println(" ");
        }
    }
}