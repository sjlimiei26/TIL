import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int count = sc.nextInt(); sc.nextLine();
        String numbers = sc.nextLine();

        int result = 0;
        if (count == 1) {
            result = Integer.parseInt(numbers);
            result *= result;
        } else {
            String[] arrNumbers = numbers.split(" ");
            int min = 0; int max = 0;
            for(String n : arrNumbers) {

                int dNum = Integer.parseInt(n);

                if (min == 0) min = dNum;
                if (max == 0) max = dNum;

                min = Math.min(min, dNum);
                max = Math.max(max, dNum);

            }

            result = min * max;
        }

        sc.close();

        System.out.println(result);
        
    }
    
}
