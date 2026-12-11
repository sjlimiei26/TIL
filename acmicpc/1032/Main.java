import java.util.Scanner;
import java.util.ArrayList;

public class Main {    
    public static void main(String[] args) {        
        Scanner sc = new Scanner(System.in);

        int count = sc.nextInt();
        sc.nextLine();

        StringBuilder result = new StringBuilder();

        while (count-- > 0) {
            String newInput = sc.nextLine();

            if (result.length() == 0) result = new StringBuilder(newInput);
            else {
                int len = Math.min(result.length(), newInput.length());
                for(int i=0; i<len; i++) {
                    if (
                        result.charAt(i) != newInput.charAt(i)
                    ) {
                        result.replace(i, i+1, "?");
                    }
                }
            }            
        }
        sc.close();
        System.out.println(result);        
    }    
}
