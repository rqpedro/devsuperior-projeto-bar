import entities.Bill;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner in = new Scanner(System.in);
        Bill b = new Bill();

        while (true) {
            System.out.print("Sexo: ");
            char resp = b.gender = in.next().toUpperCase().charAt(0);
            if (resp == 'M' || resp == 'F') {
                break;
            }
            System.out.println("Opção Inválida.");
        }

        System.out.print("Quantidade de cervejas: ");
        b.beer = in.nextInt();

        System.out.print("Quantidade de refrigerantes: ");
        b.softDrink = in.nextInt();

        System.out.print("Quantidade de espetinhos: ");
        b.barbecue = in.nextInt();

        System.out.println(b.toString());
    }
}