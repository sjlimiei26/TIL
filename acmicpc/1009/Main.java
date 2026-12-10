import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int count = sc.nextInt();

        while(count-- > 0) {

            int a = sc.nextInt();
            int b = sc.nextInt();

            int result = 1;
            for (int i=0; i<b; i++) {
                result = (result * a) % 10;
            }

            if (result == 0) result = 10;

            System.out.println(result);
        }

        sc.close();
        
    }
    
}
