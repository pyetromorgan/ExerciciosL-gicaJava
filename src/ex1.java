import java.util.Scanner;

public class ex1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int user = input.nextInt();

        if (user > 0) {
            for (int i = 1; i < 11; i++) {
                int mult = user * i;
                System.out.println(user + " x " + i + " = " + mult);
            }
        } else {
            System.out.println("Erro: Digite outro número");
        }
    }
}
