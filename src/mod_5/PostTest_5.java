package mod_5;
import java.util.Scanner;

public class PostTest_5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int bil = 1;
        int batas;

        System.out.print("Masukkan batas nilai : ");
        batas = Integer.parseInt(input.nextLine());

        while (bil <= batas) {
            if (bil % 2 == 0) {
                System.out.println(bil + " = Bilangan Genap");
            } else {
                System.out.println(bil + " = Bilangan Ganjil");
            }

            bil++;
        }

        input.close();
    }
}
