import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner en = new Scanner(System.in);

        System.out.print("Digite um ano com 4 dígitos: ");
        int ano = en.nextInt();

        boolean bissexto;

        bissexto = (ano % 400 == 0) || ((ano % 4 == 0) && (ano % 100 != 0));

        if (bissexto) {
            System.out.println(ano + " é um ano bissexto.");
        } else {
            System.out.println(ano + " não é um ano bissexto.");
        }
    }
}
