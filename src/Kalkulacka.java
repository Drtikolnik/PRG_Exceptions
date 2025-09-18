import java.util.Scanner;
import java.util.*;

public class Kalkulacka {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        double cislo1 = 0;
        double cislo2 = 0;

        for (;;){
            try {
                System.out.println("ZADEJ PRVNÍ ČÍSLO");
                cislo1 = sc.nextDouble();
                break;
            } catch (InputMismatchException e) {
                System.err.println("CHYBA! INPUT NENÍ ČÍSLO! - " + e.getMessage());
            } catch (Exception e) {
                System.err.println("CHYBA! - " + e.getMessage());
            }
            sc.nextLine();
        }
//-----
        for (;;) {
            try {
                System.out.println("ZADEJ DRUHÉ ČÍSLO");
                cislo2 = sc.nextDouble();
                break;
            } catch (InputMismatchException e) {
                System.err.println("CHYBA! INPUT NENÍ ČÍSLO! - " + e.getMessage());
            } catch (Exception e) {
                System.err.println("CHYBA! - " + e.getMessage());
            }
            sc.nextLine();
        }

//-----|-----

        System.out.println("JAKOU CHCEŠ PROVÉST OPERACI?");
        System.out.println("+");
        System.out.println("-");
        System.out.println("*");
        System.out.println("/");
        char operace = sc.next().charAt(0);
        sc.nextLine();
//-----
        switch (operace) {
            case '+':
                System.out.println(cislo1 + cislo2);
                break;

            case '-':
                System.out.println(cislo1 - cislo2);
                break;

            case '*':
                System.out.println(cislo1 * cislo2);
                break;

            case '/':
                System.out.println(cislo1 / cislo2);
                break;

            default:
                System.err.println("OPERACE NEEXISTUJE!");
                break;
        }

    }
}