package mod_5;
import java.util.Scanner;

public class MOD_5 {
    public static void main(String[] args) {
        Scanner input= new Scanner (System.in);
        int batas;
        System.out.print("Masukkan batas nilai : ");
        batas = Integer.parseInt(input.nextLine());
        for(int bil = 1; bil<= batas; bil++) {
            System.out.println(" " +bil);
        }
    }
    
}
