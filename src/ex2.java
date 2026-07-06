import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int positivos = 0;

        while (true) {
            System.out.println("Digite um número: ");
            int user= input.nextInt();
            if (user < 0) {
                break;
            }
            if (user > 0) {
                positivos ++;
            }
        }
        System.out.println("Números positivos: " + positivos);
    }
}
