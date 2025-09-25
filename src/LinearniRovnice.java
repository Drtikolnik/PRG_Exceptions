import java.util.Scanner;
import java.util.*;

public class LinearniRovnice {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        double ax = 0;
        double b = 0;

        for (;;){
            try {
                System.out.println("ZADEJ ČÍSLO ax ***pwosím bez x jinak se to wozbije D:       dekwujuu :3");
                ax = sc.nextDouble();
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
                System.out.println("ZADEJ ČÍSLO b");
                b = sc.nextDouble();
                break;
            } catch (InputMismatchException e) {
                System.err.println("CHYBA! INPUT NENÍ ČÍSLO! - " + e.getMessage());
            } catch (Exception e) {
                System.err.println("CHYBA! - " + e.getMessage());
            }
            sc.nextLine();
        }
//------


        if((ax==0)&&(b==0)) {
            System.out.println("Výsledek je nekonečno");
        } else if (ax==0) {
            System.err.println("Rovnice nemá řešení");
        } else{
            double vysledek = (b * (-1) / ax);
            System.out.println("Výsledek je: " +vysledek);
        }













/*
        try {
            double vysledek = (b * (-1)/ax);
            System.out.println("Výsledek: " + vysledek);
        } catch (InputMismatchException e) {
            System.err.println("CHYBA! INPUT NENÍ ČÍSLO! - " + e.getMessage());
        } catch (Exception e) {
            System.err.println("CHYBA! - " + e.getMessage());
        }
        sc.nextLine();

*/






/*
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
*/



    }
}