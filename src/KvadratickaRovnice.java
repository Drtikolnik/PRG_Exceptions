import java.util.Scanner;
import java.util.*;

public class KvadratickaRovnice {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        double axx = 0;
        double bx = 0;
        double c = 0;
        double D = 0;
        double x1 = 0;
        double x2 = 0;


        for (;;){
            try {
                System.out.println("ZADEJ ČÍSLO ax ***pwosím bez x jinak se to wozbije D:       dekwujuu :3");
                axx = sc.nextDouble();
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
                System.out.println("ZADEJ ČÍSLO bx ***pwosím bez x jinak se to wozbije D:       dekwujuu :3");
                bx = sc.nextDouble();
                break;
            } catch (InputMismatchException e) {
                System.err.println("CHYBA! INPUT NENÍ ČÍSLO! - " + e.getMessage());
            } catch (Exception e) {
                System.err.println("CHYBA! - " + e.getMessage());
            }
            sc.nextLine();
        }
//------
        for (;;) {
            try {
                System.out.println("ZADEJ ČÍSLO c :3");
                c = sc.nextDouble();
                break;
            } catch (InputMismatchException e) {
                System.err.println("CHYBA! INPUT NENÍ ČÍSLO! - " + e.getMessage());
            } catch (Exception e) {
                System.err.println("CHYBA! - " + e.getMessage());
            }
            sc.nextLine();
        }
//------











if (axx==0){
    if((bx==0)&&(c==0)) {
        System.out.println("Výsledek je nekonečno");
    } else if (bx==0) {
        System.err.println("Rovnice nemá řešení");
    } else{
        double vysledek = (bx * (-1) / axx);
        System.out.println("Výsledek je: " +vysledek);
    }
}else{
    D = ((bx*bx) - (4*axx*c));
    if (D<0){
        System.err.println("Rovnice nemá řešení");
    }else{
        x1 = (-bx + Math.sqrt(D))/(2*axx);
        x2 = (-bx - Math.sqrt(D))/(2*axx);

        System.out.println("x1 = " +x1);
        System.out.println("x2 = " +x2);
    }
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